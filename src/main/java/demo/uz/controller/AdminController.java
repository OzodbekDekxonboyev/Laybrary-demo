package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Controller
public class AdminController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private BookController bookController ;
    @Autowired
    private CategoryController categoryController;

    public void start() {
        boolean loop = true;
        System.out.println("Welcome Admin controller");
        while (loop){
            showMain();
            int action = getAction();
            switch (action){
                case 1:

                    bookController.start();
                    break;
                case 2:
                    categoryController.start();
                    break;
                case 3:
                    //
                    break;
                case 4:
                    //
                    break;
                case 5:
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
        System.out.println("2. Category");
        System.out.println("3. Student ");
        System.out.println("4. Profile ");
        System.out.println("5. Staff add ");
        System.out.println("0. Exit ");
    }

    public  int getAction(){
        System.out.println("Enter action :");
        return componentContainer.getScannerNumber().nextInt();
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
