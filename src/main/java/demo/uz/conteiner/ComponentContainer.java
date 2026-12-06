package demo.uz.conteiner;

import demo.uz.controller.BookController;
import demo.uz.dto.Category;
import demo.uz.dto.Profile;
import demo.uz.controller.AdminController;
import demo.uz.controller.CategoryController;
import demo.uz.controller.StaffController;
import demo.uz.repository.BookRepostry;
import demo.uz.repository.CategoryRepository;
import demo.uz.repository.ProfileRepository;
import demo.uz.repository.TableRepository;
import demo.uz.service.AuthService;
import demo.uz.service.BookService;
import demo.uz.service.CategoryService;
import demo.uz.service.InitService;

import java.util.Scanner;

public class ComponentContainer {

    public static ProfileRepository profileRepository = new ProfileRepository();

    public static CategoryRepository categoryRepository = new CategoryRepository();

    public static BookRepostry bookRepostry = new BookRepostry();

    public static TableRepository tableRepository = new TableRepository();

    public static CategoryController categoryController = new CategoryController();

    public static AdminController adminController = new AdminController();

    public static BookController bookController = new BookController();

    public static StaffController staffController = new StaffController();

    public static AuthService authService = new AuthService();

    public static InitService initService = new InitService();

    public static CategoryService categoryService = new CategoryService();

    public static BookService bookService = new BookService();

    public static Profile profile = new Profile();

    public static Category category= new Category();


    public static Scanner scannerNumber = new Scanner(System.in);

    public static Scanner scannerTxt = scannerNumber;

}
