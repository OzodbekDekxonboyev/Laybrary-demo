package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;
import demo.uz.dto.Category;
import demo.uz.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import static demo.uz.conteiner.ComponentContainer.*;
@Controller
public class CategoryController {
    @Autowired
    private ComponentContainer componentContainer;
    @Autowired
    private CategoryService categoryService ;
    @Autowired
    private Category category;


    public void start() {
        boolean loop = true;
        while (loop){
            System.out.println("Welcomto Category !");
            showMain();
            int action = getAction();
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
                    System.out.println(" not Enter local bre !");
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
        System.out.println("Enter action :");
        return componentContainer.getScannerNumber().nextInt();
    }

    public void addCategory(){
        System.out.print("Enter Title :");
        String title = componentContainer.getScannerTxt().next();
        category.setTitle(title);
        categoryService.create(category);
    }

    public void categoryList(){
         categoryService.List();
    }

    public  void deleteCategory(){
        System.out.println("Enter  id ");
        Integer  id = componentContainer.getScannerNumber().nextInt();
        categoryService.delete(id);

    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setComponentContainer(ComponentContainer componentContainer) {
        this.componentContainer = componentContainer;
    }

    public void setCategoryService(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
}
