package demo.uz.conteiner;

import demo.uz.Profile;
import demo.uz.controller.AdminController;
import demo.uz.controller.CategoryController;
import demo.uz.controller.StaffController;
import demo.uz.repository.ProfileRepository;
import demo.uz.repository.TableRepository;
import demo.uz.service.AuthService;
import demo.uz.service.InitService;

import java.util.Scanner;

public class ComponentConteiner {
    public static AuthService authService = new AuthService();
    public static Profile profile = new Profile();
    public static Scanner scannerNumber = new Scanner(System.in);
    public static Scanner scannerTxt = scannerNumber;
    public static TableRepository tableRepository = new TableRepository();
    public static InitService initService = new InitService();
    public static ProfileRepository profileRepository = new ProfileRepository();
    public static AdminController adminController = new AdminController();
    public static StaffController staffController = new StaffController();

    public static CategoryController categoryController = new CategoryController();
}
