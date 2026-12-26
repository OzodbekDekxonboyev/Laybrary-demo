package demo.uz.service;

import demo.uz.dto.Book;
import demo.uz.dto.Category;
import demo.uz.repository.BookRepostry;
import demo.uz.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private BookRepostry bookRepository;

    public boolean add(Book book) {
        if (book == null) {
            System.out.println("Kitob ma'lumotlari talab qilinadi.");
            return false;
        }
        book.setTitle(book.getTitle() == null ? null : book.getTitle().trim());
        book.setAuthor(book.getAuthor() == null ? null : book.getAuthor().trim());
        if (!isValide(book)) {
            return false;
        }
        Category category = categoryRepository.getByid(book.getCategoryId());
        if (category == null){
            System.out.println(" Bunday kategorya mavjud emas !");
            return false;
        }
        book.setCreatedDate(LocalDateTime.now());
        book.setVisible(true);

        int effectedRows = bookRepository.save(book);
        if(effectedRows == 1){
            System.out.println(" Add muofaqiyatli bajarildi ");
        }else {
            System.out.println(" Book qo'shilmadi ");
        }
        return effectedRows == 1;

    }

    public boolean isValide(Book book){
        if (book == null) {
            return false;
        }
        if(book.getTitle()==null || book.getTitle().isBlank()||book.getTitle().trim().length()<3){
            System.out.println("Kitob nomi kamida 3 ta belgidan iborat bo'lishi kerak.");
            return false;
        }
        if (book.getTitle().trim().length() > 200 || book.getAuthor()==null || book.getAuthor().isBlank()
                || book.getAuthor().trim().length()<2 || book.getAuthor().trim().length() > 150){
            System.out.println("Muallif ma'lumotini tekshiring (2-150 belgi).");
            return false;
        }
        if (book.getCategoryId() == null || book.getPublishDate() == null || book.getPublishDate().isAfter(java.time.LocalDate.now())) {
            System.out.println("Kategoriya va to'g'ri nashr sanasini kiriting.");
            return false;
        }
        if(book.getAvailableDay() ==null || book.getAvailableDay()<=0 || book.getAvailableDay() > 365){
            System.out.println("Berish muddati 1 dan 365 kungacha bo'lishi kerak.");
            return false;
        }
        return true;
    }

    public List<Book> getAll() {
        return bookRepository.getAll();
    }

    public List<Book> search(String query) {
        return bookRepository.search(query);
    }

    public List<Book> byCategory(Integer categoryId) {
        return bookRepository.getByCategory(categoryId);
    }

    public Book getById(Integer id) {
        return bookRepository.getById(id);
    }

    public boolean update(Book book) {
        if (book.getId() == null || !isValide(book) || categoryRepository.getByid(book.getCategoryId()) == null) {
            System.out.println("Kitob ma'lumotlari yoki kategoriyasi noto'g'ri.");
            return false;
        }
        boolean updated = bookRepository.update(book) == 1;
        System.out.println(updated ? "Kitob ma'lumotlari saqlandi." : "Kitob topilmadi yoki tahrirlanmadi.");
        return updated;
    }

    public void all() {
        showBooks(bookRepository.getAll());
    }

    public void showBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Kitoblar topilmadi.");
            return;
        }
        System.out.printf("%-5s %-30s %-24s %-20s %-8s%n", "ID", "Nomi", "Muallif", "Kategoriya", "Kun");
        for (Book book : books) {
            System.out.printf("%-5d %-30s %-24s %-20s %-8d%n", book.getId(), shortText(book.getTitle(), 30),
                    shortText(book.getAuthor(), 24), shortText(book.getCategory().getTitle(), 20), book.getAvailableDay());
        }
    }

    private String shortText(String value, int maxLength) {
        if (value == null) {
            return "-";
        }
        return value.length() <= maxLength ? value : value.substring(0, maxLength - 1) + "…";
    }

    public boolean delete(Integer bookId) {
        int effectedRows = bookRepository.delete(bookId);
        if (effectedRows == 1) {
            System.out.println("Kitob katalogdan olib tashlandi.");
        } else {
            System.out.println("Faol kitob topilmadi.");
        }
        return effectedRows == 1;
    }

}
