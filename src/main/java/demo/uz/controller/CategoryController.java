package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Category;
import demo.uz.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class CategoryController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private CategoryService categoryService ;
    public void start() {
        boolean loop = true;
        while (loop){
            System.out.println("*** Kategoriyalar ***");
            showMain();
            int action = componentContainer.readInt("Amal: ");
            switch (action){
                case 1:
                    categoryList();
                    break;
                case 2:
                    deleteCategory();
                    break;
                case 3:
                    addCategory();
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
        System.out.println("*** Category ***");
        System.out.println("1.Category List ");
        System.out.println("2. Delete category");
        System.out.println("3. Add category ");
        System.out.println("0. Exit ");
    }

    public  int getAction(){
        return componentContainer.readInt("Amal: ");
    }

    public void addCategory(){
        String title = componentContainer.readLine("Kategoriya nomi: ");
        Category category = new Category();
        category.setTitle(title);
        categoryService.create(category);
    }

    public void categoryList(){
         categoryService.List();
    }

    public  void deleteCategory(){
        Integer id = componentContainer.readInt("O'chiriladigan kategoriya ID: ");
        categoryService.delete(id);

    }

    public void setComponentContainer(ComponentContainer componentContainer) {
        this.componentContainer = componentContainer;
    }

    public void setCategoryService(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
}
