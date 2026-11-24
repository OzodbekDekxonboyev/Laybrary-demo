package demo.uz;

import java.util.Scanner;

public class MainController {
    public void start() {
        boolean loop = true;
        while (loop){
            TableRepository tableRepository = new TableRepository();
            tableRepository.createdTable();
            showMain();
            InitService initService = new InitService();
            initService.initAdmin("ad4549940");
            int action = getAction();
            switch (action){
                case 1:

                    break;
                case 2:
                    ///
                    break;
                case 3:
                    //
                    break;
                case 4:
                    //
                    break;
                case 5:
                    //
                    break;
                case 0:
                    loop = false;
                    break;
                default:
                    System.out.println(" not Enter local bre !");
            }
        }
    }
    public static void showMain(){
        System.out.println("***Main***");
        System.out.println("1.BookList");
        System.out.println("2. Search");
        System.out.println("3. ByCategory");
        System.out.println("4. Login ");
        System.out.println("5. Registration ");
        System.out.println("0. Exit ");
    }

    public static int getAction(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter action :");
        return scanner.nextInt();
    }
    
}
