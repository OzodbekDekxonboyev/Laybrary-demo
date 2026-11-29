package demo.uz.controller;

import static demo.uz.conteiner.ComponentContainer.*;

public class AdminController {

    public void start() {
        boolean loop = true;
        System.out.println("Welcome Admin controller");
        while (loop){
            showMain();
            int action = getAction();
            switch (action){
                case 1:
                    bookController.start();
                    break;
                case 2:
                    categoryController.start();
                    break;
                case 3:
                    //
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


    public  void showMain(){
        System.out.println("***  Main  ***");
        System.out.println("1. Book ");
        System.out.println("2. Category");
        System.out.println("3. Student ");
        System.out.println("4. Profile ");
        System.out.println("5. Staff add ");
        System.out.println("0. Exit ");
    }

    public  int getAction(){
        System.out.println("Enter action :");
        return scannerNumber.nextInt();
    }
}
