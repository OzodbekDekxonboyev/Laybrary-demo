package demo.uz;

import java.util.Scanner;

public class MainController {
    public void start() {
        TableRepository tableRepository = new TableRepository();
        InitService initService = new InitService();
        initService.initTestStudent("FB1287750");
        initService.initTestStuff("fa4549980");
        tableRepository.createdTable();
        initService.initAdmin("ad4549940");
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
                case 3:
                    //
                    break;
                case 4:
                    login();
                    break;
                case 5:
                    registration();
                    break;
                case 0:
                    loop = false;
                    break;
                default:
                    System.out.println(" not Enter local bre !");
            }
        }
    }
    public void registration() {
        AuthService authService = new AuthService();
        Scanner  scanner = new Scanner(System.in);
        System.out.print("Enter Name :");
        String name = scanner.next();

        System.out.println("Enter Surname");
        String surname = scanner.next();

        System.out.println("Enter Login :");
        String login = scanner.next();

        System.out.println("Enter Password :");
        String password = scanner.next();

        System.out.println("Enter Phone :");
        String phone = scanner.next();

        Profile profile = new Profile();
        profile.setName(name);
        profile.setSurname(surname);
        profile.setLogin(login);
        profile.setPassword(password);
        profile.setPhone(phone);

    }


    public  void showMain(){
        System.out.println("***Main***");
        System.out.println("1.BookList");
        System.out.println("2. Search");
        System.out.println("3. ByCategory");
        System.out.println("4. Login ");
        System.out.println("5. Registration ");
        System.out.println("0. Exit ");
    }

    public  int getAction(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter action :");
        return scanner.nextInt();
    }

    public  void login(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Login :");
        String login = scanner.next();

        System.out.println("Enter password :");
        String password = scanner.next();
        AuthService authService = new AuthService();
        authService.login(login,password);

    }
}
