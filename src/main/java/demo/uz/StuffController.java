package demo.uz;

import java.util.Scanner;

public class StuffController {
    public void start() {
        boolean loop = true;
        while (loop){
            showMain();
            int action = getAction();
            switch (action){
                case 1:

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
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter action :");
        return scanner.nextInt();
    }
}
