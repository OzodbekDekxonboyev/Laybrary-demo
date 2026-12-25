package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Profile;
import demo.uz.repository.TableRepository;
import demo.uz.service.AuthService;
import demo.uz.service.BookService;
import demo.uz.service.InitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@ComponentScan(basePackages = "demo.uz")
@Controller
public class  MainController {
    @Autowired
    private Profile profile;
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

    public void start() {
        tableRepository.createdTable();
        initService.initAdmin("ad4549940");
        boolean loop = true;
        while (loop){
            showMain();
            int action = getAction();
            switch (action){
                case 1:
                    bookService.all();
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

    private void bookList() {

    }

    public  void showMain(){
        System.out.println("***Main***");
        System.out.println("1. BookList");
        System.out.println("2. Search");
        System.out.println("3. ByCategory");
        System.out.println("4. Login ");
        System.out.println("5. Registration ");
        System.out.println("0. Exit ");
        
    }

    public  int getAction(){
        System.out.println("Enter action :");
        return componentContainer.getScannerNumber().nextInt();
    }

    public  void login(){
        System.out.print("Enter Login :");
        String login = componentContainer.getScannerTxt().next();

        System.out.println("Enter password :");
        String password = componentContainer.getScannerTxt().next();

        profile.setLogin(login);
        profile.setPassword(password);

        authService.login(login,password);

    }

    public void registration() {
        System.out.print("Enter Name :");
        String name = componentContainer.getScannerTxt().next();

        System.out.println("Enter Surname");
        String surname = componentContainer.getScannerTxt().next();

        System.out.println("Enter Login :");
        String login = componentContainer.getScannerTxt().next();

        System.out.println("Enter Password :");
        String password = componentContainer.getScannerTxt().next();

        System.out.println("Enter Phone :");
        String phone = componentContainer.getScannerTxt().next();

        profile.setName(name.trim());
        profile.setSurname(surname.trim());
        profile.setLogin(login.trim());
        profile.setPassword(password.trim());
        profile.setPhone(phone.trim());
        authService.registration(profile);
    }
}
