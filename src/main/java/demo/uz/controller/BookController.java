package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Book;
import demo.uz.service.BookService;

import java.time.LocalDate;

import static demo.uz.conteiner.ComponentContainer.*;

public class BookController {


    private BookService bookService;



    public void setBookService(BookService bookService) {
        this.bookService = bookService;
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

    private void bookList() {
        System.out.println("---- Kitoblar ro'yxati ----");
        bookService.all();
    }

    private void addBook() {
        scannerTxt.nextLine(); // Clear the newline left by the menu's nextInt().

        System.out.print("Enter title : ");
        String title = scannerTxt.nextLine();

        System.out.print("Enter author : ");
        String author = scannerTxt.nextLine();

        System.out.print("Enter category : ");
        Integer  categoryId  = scannerNumber.nextInt();

        System.out.print("Enter availbleDays :");
        Integer availableDay = scannerNumber.nextInt();
        scannerNumber.nextLine(); // Consume the newline after the number.

        System.out.print("Enter publishDate(yyyy-MM-dd) : ");
        String publish_data = scannerTxt.nextLine();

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
            return scannerNumber.nextInt();
        }


    public void search(){
        System.out.println("Enter query :");
        String query = scannerTxt.nextLine();

        bookService.search(query);

    }




}
