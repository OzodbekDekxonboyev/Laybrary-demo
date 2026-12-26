package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Profile;
import demo.uz.service.AuthService;
import demo.uz.service.TakenBookService;
import demo.uz.repository.ProfileRepository;
import demo.uz.enums.ProfileStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class AdminController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private BookController bookController ;
    @Autowired
    private CategoryController categoryController;
    @Autowired
    private ProfileController profileController;
    @Autowired
    private AuthService authService;
    @Autowired
    private TakenBookService takenBookService;
    @Autowired
    private ProfileRepository profileRepository;

    public void start(Profile admin) {
        boolean loop = true;
        System.out.println("Xush kelibsiz, administrator.");
        while (loop){
            Profile current = profileRepository.getById(admin.getId());
            if (current == null || current.getStatus() != ProfileStatus.ACTIVE) {
                System.out.println("Hisob bloklangan yoki topilmadi. Tizimdan chiqdingiz.");
                break;
            }
            showMain();
            int action = componentContainer.readInt("Amal: ");
            switch (action){
                case 1:
                    bookController.start();
                    break;
                case 2:
                    categoryController.start();
                    break;
                case 3:
                    profileController.start(admin);
                    break;
                case 4:
                    showReports();
                    break;
                case 5:
                    createStaff(admin);
                    break;
                case 0:
                    loop = false;
                    break;
                default:
                    System.out.println("Noto'g'ri amal.");
            }
        }
    }

    public  void showMain(){
        System.out.println("*** Administrator menyusi ***");
        System.out.println("1. Kitoblar");
        System.out.println("2. Kategoriyalar");
        System.out.println("3. Profil va foydalanuvchilar");
        System.out.println("4. Hisobotlar");
        System.out.println("5. Xodim yaratish");
        System.out.println("0. Chiqish");
    }

    public  int getAction(){
        return componentContainer.readInt("Amal: ");
    }

    private void createStaff(Profile admin) {
        Profile staff = new Profile();
        staff.setName(componentContainer.readLine("Ism: "));
        staff.setSurname(componentContainer.readLine("Familiya: "));
        staff.setLogin(componentContainer.readLine("Login: "));
        staff.setPassword(componentContainer.readLine("Vaqtinchalik parol (kamida 8 belgi): "));
        staff.setPhone(componentContainer.readLine("Telefon (998XXXXXXXXX): "));
        authService.createStaff(admin, staff);
    }

    private void showReports() {
        boolean loop = true;
        while (loop) {
            System.out.println("1. Faol berishlar  2. Barcha tarix  3. Muddati o'tgan  4. Kitob bo'yicha tarix  5. Talaba statistikasi  0. Orqaga");
            switch (componentContainer.readInt("Hisobot: ")) {
                case 1 -> takenBookService.showLoans(takenBookService.activeLoans());
                case 2 -> takenBookService.showLoans(takenBookService.allHistory());
                case 3 -> takenBookService.showLoans(takenBookService.overdueLoans());
                case 4 -> {
                    bookController.bookList();
                    takenBookService.showLoans(takenBookService.historyForBook(componentContainer.readInt("Kitob ID: ")));
                }
                case 5 -> takenBookService.countByStudent().forEach(row ->
                        System.out.println(row.studentId() + " | " + row.studentName() + " | " + row.count()));
                case 0 -> loop = false;
                default -> System.out.println("Noto'g'ri amal.");
            }
        }
    }

    public void setComponentContainer(ComponentContainer componentContainer) {
        this.componentContainer = componentContainer;
    }

    public void setBookController(BookController bookController) {
        this.bookController = bookController;
    }

    public void setCategoryController(CategoryController categoryController) {
        this.categoryController = categoryController;
    }
}
