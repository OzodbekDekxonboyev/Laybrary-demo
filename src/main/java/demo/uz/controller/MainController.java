package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Profile;
import demo.uz.enums.ProfileRole;
import demo.uz.repository.TableRepository;
import demo.uz.service.AuthService;
import demo.uz.service.BookService;
import demo.uz.service.CategoryService;
import demo.uz.service.InitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class  MainController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private  AuthService authService ;
    @Autowired
    private InitService initService ;
    @Autowired
    private TableRepository tableRepository ;
    @Autowired
    private BookService bookService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private StudentController studentController;
    @Autowired
    private StaffController staffController;
    @Autowired
    private AdminController adminController;

    public void start() {
        tableRepository.createdTable();
        initService.initAdminFromEnvironment();
        boolean loop = true;
        while (loop){
            showMain();
            int action = getAction();
            switch (action){
                case 1:
                    bookService.all();
                    break;
                case 2:
                    bookService.showBooks(bookService.search(componentContainer.readLine("Qidiruv so'zi: ")));
                    break;
                case 3:
                    categoryServiceList();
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

    private void categoryServiceList() {
        java.util.List<demo.uz.dto.Category> categories = categoryService.getAll();
        if (categories.isEmpty()) {
            System.out.println("Kategoriyalar hozircha mavjud emas.");
            return;
        }
        categories.forEach(category -> System.out.println(category.getId() + ". " + category.getTitle()));
        int categoryId = componentContainer.readInt("Kategoriya ID: ");
        bookService.showBooks(bookService.byCategory(categoryId));
    }

    public  void showMain(){
        System.out.println("*** Kutubxona ***");
        System.out.println("1. Kitoblar ro'yxati");
        System.out.println("2. Kitob qidirish");
        System.out.println("3. Kategoriya bo'yicha ko'rish");
        System.out.println("4. Tizimga kirish");
        System.out.println("5. Talaba sifatida ro'yxatdan o'tish");
        System.out.println("0. Chiqish");
        
    }

    public  int getAction(){
        System.out.println("Enter action :");
        return componentContainer.readInt("");
    }

    public  void login(){
        String login = componentContainer.readLine("Login: ");
        String password = componentContainer.readLine("Parol: ");
        Profile profile = authService.login(login, password);
        if (profile == null) {
            return;
        }
        if (profile.getRole() == ProfileRole.STUDENT) {
            studentController.start(profile);
        } else if (profile.getRole() == ProfileRole.STAFF) {
            staffController.start(profile);
        } else if (profile.getRole() == ProfileRole.ADMIN) {
            adminController.start(profile);
        }

    }

    public void registration() {
        demo.uz.dto.Profile profile = new demo.uz.dto.Profile();
        profile.setName(componentContainer.readLine("Ism: "));
        profile.setSurname(componentContainer.readLine("Familiya: "));
        profile.setLogin(componentContainer.readLine("Login: "));
        profile.setPassword(componentContainer.readLine("Parol: "));
        profile.setPhone(componentContainer.readLine("Telefon (998XXXXXXXXX): "));
        authService.registration(profile);
    }
}
