package demo.uz.service;

import demo.uz.dto.Profile;
import demo.uz.dto.TakenBook;
import demo.uz.enums.ProfileRole;
import demo.uz.enums.ProfileStatus;
import demo.uz.repository.ProfileRepository;
import demo.uz.repository.TakenBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Service
public class TakenBookService {
    @Autowired
    private TakenBookRepository takenBookRepository;
    @Autowired
    private ProfileRepository profileRepository;

    @Transactional
    public boolean borrow(Profile actor, Integer studentId, Integer bookId) {
        if (actor == null || (actor.getRole() != ProfileRole.STUDENT && actor.getRole() != ProfileRole.STAFF
                && actor.getRole() != ProfileRole.ADMIN)) {
            System.out.println("Kitob berish uchun ruxsat yo'q.");
            return false;
        }
        if (actor.getRole() == ProfileRole.STUDENT && !actor.getId().equals(studentId)) {
            System.out.println("Talaba faqat o'z nomiga kitob olishi mumkin.");
            return false;
        }
        Profile student = profileRepository.getById(studentId);
        if (student == null || student.getRole() != ProfileRole.STUDENT || student.getStatus() != ProfileStatus.ACTIVE) {
            System.out.println("Faol talaba profili topilmadi.");
            return false;
        }
        Integer availableDays = takenBookRepository.lockVisibleBookAndGetLoanDays(bookId);
        if (availableDays == null || availableDays < 1) {
            System.out.println("Ko'rsatilgan faol kitob topilmadi.");
            return false;
        }
        if (takenBookRepository.hasActiveLoan(bookId)) {
            System.out.println("Bu kitob hozir boshqa foydalanuvchida.");
            return false;
        }
        LocalDate borrowedDate = LocalDate.now();
        LocalDate dueDate = borrowedDate.plusDays(availableDays);
        takenBookRepository.create(studentId, bookId, Date.valueOf(borrowedDate), Date.valueOf(dueDate), null);
        System.out.println("Kitob berildi. Qaytarish muddati: " + dueDate);
        return true;
    }

    @Transactional
    public boolean returnForStudent(Profile student, Integer loanId) {
        int rows = takenBookRepository.returnForStudent(loanId, student.getId(), Date.valueOf(LocalDate.now()));
        printReturnResult(rows);
        return rows == 1;
    }

    @Transactional
    public boolean returnByStaff(Integer loanId) {
        int rows = takenBookRepository.returnByStaff(loanId, Date.valueOf(LocalDate.now()));
        printReturnResult(rows);
        return rows == 1;
    }

    public List<TakenBook> activeForStudent(Integer studentId) { return takenBookRepository.activeForStudent(studentId); }
    public List<TakenBook> historyForStudent(Integer studentId) { return takenBookRepository.historyForStudent(studentId); }
    public List<TakenBook> activeLoans() { return takenBookRepository.activeLoans(); }
    public List<TakenBook> overdueLoans() { return takenBookRepository.overdueLoans(); }
    public List<TakenBook> overdueForStudent(Integer studentId) { return takenBookRepository.overdueForStudent(studentId); }
    public List<TakenBook> historyForBook(Integer bookId) { return takenBookRepository.historyForBook(bookId); }
    public List<TakenBook> allHistory() { return takenBookRepository.allHistory(); }
    public List<TakenBookRepository.StudentBookCount> countByStudent() { return takenBookRepository.countByStudent(); }

    public void showLoans(List<TakenBook> loans) {
        if (loans.isEmpty()) {
            System.out.println("Kitob berish yozuvlari topilmadi.");
            return;
        }
        System.out.printf("%-5s %-6s %-24s %-28s %-12s %-12s %-12s %-10s%n",
                "ID", "Talaba", "F.I.Sh.", "Kitob", "Olgan", "Muddat", "Qaytargan", "Holat");
        for (TakenBook loan : loans) {
            System.out.printf("%-5d %-6d %-24s %-28s %-12s %-12s %-12s %-10s%n", loan.getId(),
                    loan.getStudentId(), shortText(loan.getStudentName(), 24), shortText(loan.getBookTitle(), 28),
                    loan.getCreatedDate(), loan.getDueDate(),
                    loan.getReturnedDate() == null ? "-" : loan.getReturnedDate(), loan.getStatus());
        }
    }

    private String shortText(String value, int maxLength) {
        return value.length() <= maxLength ? value : value.substring(0, maxLength - 1) + "…";
    }

    private void printReturnResult(int rows) {
        System.out.println(rows == 1 ? "Kitob qaytarildi." : "Faol berish yozuvi topilmadi.");
    }
}