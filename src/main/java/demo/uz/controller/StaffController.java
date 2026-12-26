package demo.uz.controller;

import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Profile;
import demo.uz.service.TakenBookService;
import demo.uz.repository.ProfileRepository;
import demo.uz.enums.ProfileStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class StaffController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private BookController bookController;
    @Autowired
    private CategoryController categoryController;
    @Autowired
    private ProfileController profileController;
    @Autowired
    private TakenBookService takenBookService;
    @Autowired
    private ProfileRepository profileRepository;

    public void start(Profile staff) {
        boolean loop = true;
        System.out.println("Xush kelibsiz, xodim.");
        while (loop){
            Profile current = profileRepository.getById(staff.getId());
            if (current == null || current.getStatus() != ProfileStatus.ACTIVE) {
                System.out.println("Hisob bloklangan yoki topilmadi. Tizimdan chiqdingiz.");
                break;
            }
            showMain();
            int action = componentContainer.readInt("Amal: ");
            switch (action){
                case 1:
                    bookController.start();
                    break;
                case 2:
                    categoryController.categoryList();
                    break;
                case 3:
                    profileController.start(staff);
                    break;
                case 4:
                    issueBook(staff);
                    break;
                case 5:
                    takenBookService.showLoans(takenBookService.activeLoans());
                    takenBookService.returnByStaff(staff, componentContainer.readInt("Qaytariladigan berish ID: "));
                    break;
                case 6:
                    showReports();
                    break;
                case 0:
                    loop = false;
                    break;
                default:
                    System.out.println("Noto'g'ri amal.");
            }
        }
    }

    public  void showMain(){
        System.out.println("*** Xodim menyusi ***");
        System.out.println("1. Kitoblarni boshqarish");
        System.out.println("2. Kategoriyalarni ko'rish");
        System.out.println("3. Talabalar va hisob holati");
        System.out.println("4. Talabaga kitob berish");
        System.out.println("5. Kitob qaytarishni qayd etish");
        System.out.println("6. Hisobotlar");
        System.out.println("0. Chiqish");
    }

    public  int getAction(){
        return componentContainer.readInt("Amal: ");
    }

    private void issueBook(Profile staff) {
        System.out.println("Talaba ID sini kiriting:");
        int studentId = componentContainer.readInt("Talaba ID: ");
        bookController.bookList();
        int bookId = componentContainer.readInt("Kitob ID: ");
        takenBookService.borrow(staff, studentId, bookId);
    }

    private void showReports() {
        System.out.println("1. Faol berishlar  2. Muddati o'tgan  3. Barcha tarix  4. Talaba statistikasi");
        switch (componentContainer.readInt("Hisobot: ")) {
            case 1 -> takenBookService.showLoans(takenBookService.activeLoans());
            case 2 -> takenBookService.showLoans(takenBookService.overdueLoans());
            case 3 -> takenBookService.showLoans(takenBookService.allHistory());
            case 4 -> takenBookService.countByStudent().forEach(row ->
                    System.out.println(row.studentId() + " | " + row.studentName() + " | " + row.count()));
            default -> System.out.println("Noto'g'ri amal.");
        }
    }

    public void setComponentContainer(ComponentContainer componentContainer) {
        this.componentContainer = componentContainer;
    }

    public void setBookController(BookController bookController) {
        this.bookController = bookController;
    }
}
