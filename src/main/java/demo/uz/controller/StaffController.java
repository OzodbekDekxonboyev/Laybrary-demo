package demo.uz.controller;

import demo.uz.conteiner.ComponentContainer;

import static demo.uz.conteiner.ComponentContainer.*;

public class StaffController {
    private ComponentContainer componentContainer;

    private BookController bookController;

    public void setComponentContainer(ComponentContainer componentContainer) {
        this.componentContainer = componentContainer;
    }

    public void setBookController(BookController bookController) {
        this.bookController = bookController;
    }

    public void start() {
        boolean loop = true;
        System.out.println("welcome staff controller");
        while (loop){
            showMain();
            int action = getAction();
            switch (action){
                case 1:
                    bookController.start();
                    break;
                case 2:
                    ///
                    break;
                case 0:
                    loop = false;
                    break;
                default:
                    System.out.println(" not Enter local bre !");
            }
        }
    }

    public  void showMain(){
        System.out.println("***  Main  ***");
        System.out.println("1. Book ");
        System.out.println("2. Student");
        System.out.println("0. Exit ");
    }

    public  int getAction(){
        System.out.println("Enter action :");
        return componentContainer.getScannerNumber().nextInt();
    }
}
