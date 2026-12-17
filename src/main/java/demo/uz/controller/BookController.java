package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Book;
import demo.uz.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;



@Controller
public class BookController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private BookService bookService;

    public void bookList() {
        System.out.println("---- Kitoblar ro'yxati ----");
        bookService.all();
    }

    public void start() {
            boolean loop = true;
            System.out.println("Welcome book  controller");
            while (loop) {
                showMain();
                int action = getAction();
                switch (action) {
                    case 1:
                        bookList();
                        break;
                    case 2:

                        break;
                    case 3:
                        addBook();

                        break;
                    case 4:
                        //
                        break;
                    case 5:
                        break;
                    case 0:
                        loop = false;
                        break;
                    default:
                        System.out.println(" not Enter local bre !");
                }
            }
        }

    private void addBook() {

        System.out.print("Enter title : ");
        String title = componentContainer.getScannerTxt().nextLine();

        System.out.print("Enter author : ");
        String author = componentContainer.getScannerTxt().nextLine();

        System.out.print("Enter category : ");
        Integer  categoryId  = componentContainer.getScannerNumber().nextInt();

        System.out.print("Enter availbleDays :");
        Integer availableDay = componentContainer.getScannerNumber().nextInt();

        System.out.print("Enter publishDate(yyyy-MM-dd) : ");
        String publish_data = componentContainer.getScannerTxt().nextLine();

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategoryId(categoryId);
        book.setAvailableDay(availableDay);
        book.setLocalDate(LocalDate.parse(publish_data));
        bookService.add(book);
    }

    public  void showMain() {
        System.out.println("***  Book   ***");
        System.out.println("1. Book List  ");
        System.out.println("2. Search ");
        System.out.println("3. Add book  ");
        System.out.println("4. Remove book  ");
        System.out.println("5. Books on hand  ");
        System.out.println("6. Book history ");
        System.out.println("7. Best books ");
        System.out.println("0. Exit ");
    }

    public  int getAction(){
            System.out.println("Enter action :");
            return componentContainer.getScannerNumber().nextInt();
        }


    public void search(){
        System.out.println("Enter query :");
        String query = componentContainer.getScannerTxt().nextLine();

        bookService.search(query);

    }

    public void setComponentContainer(ComponentContainer componentContainer) {
        this.componentContainer = componentContainer;
    }

    public void setBookService(BookService bookService) {
        this.bookService = bookService;
    }




}
