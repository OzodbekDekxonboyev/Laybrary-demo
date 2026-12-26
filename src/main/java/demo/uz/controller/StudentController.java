package demo.uz.controller;

import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Profile;
import demo.uz.dto.Category;
import demo.uz.service.BookService;
import demo.uz.service.CategoryService;
import demo.uz.service.TakenBookService;
import demo.uz.repository.ProfileRepository;
import demo.uz.enums.ProfileStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private BookService bookService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private TakenBookService takenBookService;
    @Autowired
    private ProfileRepository profileRepository;

    public void start(Profile student) {
        System.out.println("Xush kelibsiz, " + student.getName() + ".");
        System.out.println("Muddatidan o'tgan kitoblar:");
        takenBookService.showLoans(takenBookService.overdueForStudent(student.getId()));
        boolean loop = true;
        while (loop){
            Profile current = profileRepository.getById(student.getId());
            if (current == null || current.getStatus() != ProfileStatus.ACTIVE) {
                System.out.println("Hisob bloklangan yoki topilmadi. Tizimdan chiqdingiz.");
                break;
            }
            showMain();
            int action = componentContainer.readInt("Amal: ");
            switch (action){
                case 1:
                    bookService.all();
                    break;
                case 2:
                    bookService.showBooks(bookService.search(componentContainer.readLine("Qidiruv so'zi: ")));
                    break;
                case 3:
                    listByCategory();
                    break;
                case 4:
                    bookService.all();
                    takenBookService.borrow(student, student.getId(), componentContainer.readInt("Kitob ID: "));
                    break;
                case 5:
                    takenBookService.showLoans(takenBookService.activeForStudent(student.getId()));
                    takenBookService.returnForStudent(student, componentContainer.readInt("Qaytariladigan berish ID: "));
                    break;
                case 6:
                    takenBookService.showLoans(takenBookService.activeForStudent(student.getId()));
                    break;
                case 7:
                    takenBookService.showLoans(takenBookService.historyForStudent(student.getId()));
                    break;
                case 0:
                    loop = false;
                    break;
                default:
                    System.out.println(" not Enter local bre !");
            }
        }
    }

    public void  showMain(){
        System.out.println("*** Talaba menyusi ***");
        System.out.println("1. Kitoblar ro'yxati");
        System.out.println("2. Kitob qidirish");
        System.out.println("3. Kategoriya bo'yicha ko'rish");
        System.out.println("4. Kitob olish");
        System.out.println("5. Kitob qaytarish");
        System.out.println("6. Qo'limdagi kitoblar");
        System.out.println("7. Kitoblar tarixi");
        System.out.println("0. Chiqish");
    }

    private void listByCategory() {
        for (Category category : categoryService.getAll()) {
            System.out.println(category.getId() + ". " + category.getTitle());
        }
        int categoryId = componentContainer.readInt("Kategoriya ID: ");
        bookService.showBooks(bookService.byCategory(categoryId));
    }

    public void setComponentContainer(ComponentContainer componentContainer) {
        this.componentContainer = componentContainer;
    }
}
