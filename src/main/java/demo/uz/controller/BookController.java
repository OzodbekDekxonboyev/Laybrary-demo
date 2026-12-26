package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Book;
import demo.uz.dto.Category;
import demo.uz.service.BookService;
import demo.uz.service.CategoryService;
import demo.uz.service.TakenBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class BookController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private BookService bookService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private TakenBookService takenBookService;

    public void bookList() {
        System.out.println("---- Kitoblar ro'yxati ----");
        bookService.all();
    }

    public void start() {
            boolean loop = true;
            System.out.println("*** Kitoblarni boshqarish ***");
            while (loop) {
                showMain();
                int action = componentContainer.readInt("Amal: ");
                switch (action) {
                    case 1:
                        bookList();
                        break;
                    case 2:
                        search();
                        break;
                    case 3:
                        addBook();

                        break;
                    case 4:
                        editBook();
                        break;
                    case 5:
                        deleteBook();
                        break;
                    case 6:
                        takenBookService.showLoans(takenBookService.activeLoans());
                        break;
                    case 7:
                        takenBookService.showLoans(takenBookService.allHistory());
                        break;
                    case 0:
                        loop = false;
                        break;
                    default:
                        System.out.println("Noto'g'ri amal.");
                }
            }
        }

    private void addBook() {

        Book book = new Book();
        readBookFields(book);
        bookService.add(book);
    }

    private void editBook() {
        bookList();
        int id = componentContainer.readInt("Tahrirlanadigan kitob ID: ");
        Book book = bookService.getById(id);
        if (book == null) {
            System.out.println("Faol kitob topilmadi.");
            return;
        }
        book.setId(id);
        readBookFields(book);
        bookService.update(book);
    }

    private void readBookFields(Book book) {
        book.setTitle(componentContainer.readLine("Kitob nomi: "));
        book.setAuthor(componentContainer.readLine("Muallif: "));
        for (Category category : categoryService.getAll()) {
            System.out.println(category.getId() + ". " + category.getTitle());
        }
        book.setCategoryId(componentContainer.readInt("Kategoriya ID: "));
        book.setAvailableDay(componentContainer.readInt("Berish muddati (kun): "));
        book.setPublishDate(componentContainer.readDate("Nashr sanasi (yyyy-MM-dd): "));
    }

    private void deleteBook() {
        int id = componentContainer.readInt("O'chiriladigan kitob ID: ");
        bookService.delete(id);
    }

    public  void showMain() {
        System.out.println("1. Ro'yxat  2. Qidirish  3. Yangi kitob  4. Tahrirlash");
        System.out.println("5. Katalogdan olib tashlash  6. Hozirgi berishlar  7. Berishlar tarixi  0. Orqaga");
    }

    public  int getAction(){
            return componentContainer.readInt("Amal: ");
        }


    public void search(){
        String query = componentContainer.readLine("Qidiruv so'zi: ");
        bookService.showBooks(bookService.search(query));

    }

    public void setComponentContainer(ComponentContainer componentContainer) {
        this.componentContainer = componentContainer;
    }

    public void setBookService(BookService bookService) {
        this.bookService = bookService;
    }




}
