package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Book;

import java.time.LocalDate;

import static demo.uz.conteiner.ComponentContainer.*;

public class BookController {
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
        System.out.print("Enter title : ");
        String  title = scannerTxt.next();

        System.out.print("Enter author : ");
        String  author  = scannerTxt.next();

        System.out.print("Enter category : ");
        Integer  category  = scannerNumber.nextInt();

        System.out.print("Enter availbleDays :");
        Integer availableDay = scannerNumber.nextInt();

        System.out.print("Enter publishDate(yyyy-MM-dd) : ");
        String  publish_data = scannerTxt.next();

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        book.setAvailableDay(availableDay);
        book.setPublish_date(LocalDate.parse(publish_data));
        bookService.add(book);
    }


    public  void showMain(){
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
}
