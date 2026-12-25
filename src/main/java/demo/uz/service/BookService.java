package demo.uz.service;

import demo.uz.dto.Book;
import demo.uz.dto.Category;
import demo.uz.repository.BookRepostry;
import demo.uz.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private BookRepostry bookRepository;

    public void add(Book book) {
        if (!isValide(book)) {
            return;
        }
        Category category = categoryRepository.getByid(book.getCategoryId());
        if (category == null){
            System.out.println(" Bunday kategorya mavjud emas !");
            return;
        }
        book.setCreatedDate(LocalDateTime.now());
        book.setVisible(true);

        int effectedRows = bookRepository.save(book);
        if(effectedRows == 1){
            System.out.println(" Add muofaqiyatli bajarildi ");
        }else {
            System.out.println(" Book qo'shilmadi ");
        }

    }

    public boolean isValide(Book book){
        if(book.getTitle()==null || book.getTitle().isBlank()||book.getTitle().trim().length()<3){
            System.out.println(" Title required ");
            return false;
        }
        if (book.getAuthor()==null || book.getAuthor().isBlank() || book.getAuthor().length()<3){
            System.out.println(" Author required ");
            return false;
        }
        if(book.getAvailableDay() ==null || book.getAvailableDay()<=0){
            System.out.println(" Berilishi kk bo'lgn kunni ayting ");
            return false;
        }
        return true;
    }

    public  void all(){
        List<Book> bookList = bookRepository.getAll();
        System.out.printf("-------------------------------------------------------------------%n");
        System.out.printf("                               Book list                        %n");
        System.out.printf("-------------------------------------------------------------------%n");
        System.out.printf("| %-4s | %-20s | %-15s | %-15s |%n", "Id", "Title", "Author", "Category name");
        System.out.printf("-------------------------------------------------------------------%n");
        bookList.forEach(book -> {
            System.out.printf("| %-4d | %-20s | %-15s | %-15s |%n", book.getId(), book.getTitle(), book.getAuthor(), book.getCategory().getTitle());
        });
        System.out.printf("-------------------------------------------------------------------%n");
    }

    public  void search(String query ){
        List<Book> bookList = bookRepository.search(query);
        bookList.forEach(book -> {
            System.out.println(book.getId()+" | "+book.getAuthor()+" | "+book.getTitle()+" | "+book.getCategory().getTitle());
        });
    }

    public void delete(Integer bookId) {
        int effectedRows = bookRepository.delete(bookId);
        if (effectedRows == 1) {
            System.out.println("Book deleted");
        } else {
            System.out.println("Book not deleted");
        }
    }

}
