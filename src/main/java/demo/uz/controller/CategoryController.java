package demo.uz.controller;


import demo.uz.conteiner.ComponentContainer;

import static demo.uz.conteiner.ComponentContainer.*;

public class CategoryController {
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
        return scannerNumber.nextInt();
    }

    public void addCategory(){
        System.out.print("Enter Title :");
        String title = ComponentContainer.scannerTxt.next();
        ComponentContainer.category.setTitle(title);
        ComponentContainer.categoryService.create(category);
    }

    public void categoryList(){
         ComponentContainer.categoryService.List();
    }

    public  void deleteCategory(){
        System.out.println("Enter  id ");
        Integer  id = ComponentContainer.scannerNumber.nextInt();
        categoryService.delete(id);

    }
}
