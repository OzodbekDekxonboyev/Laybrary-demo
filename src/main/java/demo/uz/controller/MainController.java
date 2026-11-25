package demo.uz.controller;

import demo.uz.conteiner.ComponentConteiner;
import demo.uz.service.AuthService;
import demo.uz.service.InitService;
import demo.uz.Profile;
import demo.uz.repository.TableRepository;

import java.util.Scanner;

import static demo.uz.conteiner.ComponentConteiner.*;


public class MainController {


    public void start() {
        ComponentConteiner.tableRepository.createdTable();
       ComponentConteiner.initService.initAdmin("ad4549940");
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
        System.out.println("Enter action :");
        return scannerNumber.nextInt();
    }

    public  void login(){
        System.out.print("Enter Login :");
        String login = scannerTxt.next();

        System.out.println("Enter password :");
        String password = scannerTxt.next();

        profile.setLogin(login);
        profile.setPassword(password);

        authService.login(login,password);

    }

    public void registration() {
        System.out.print("Enter Name :");
        String name = scannerTxt.next();

        System.out.println("Enter Surname");
        String surname = scannerTxt.next();

        System.out.println("Enter Login :");
        String login = scannerTxt.next();

        System.out.println("Enter Password :");
        String password = scannerTxt.next();

        System.out.println("Enter Phone :");
        String phone = scannerTxt.next();

        profile.setName(name.trim());
        profile.setSurname(surname.trim());
        profile.setLogin(login.trim());
        profile.setPassword(password.trim());
        profile.setPhone(phone.trim());
        authService.registration(profile);
    }
}
