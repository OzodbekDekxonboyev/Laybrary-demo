package demo.uz.service;

import demo.uz.dto.Category;
import demo.uz.repository.ConnectionRepository;

import java.sql.*;
import java.time.LocalDateTime;


import static demo.uz.conteiner.ComponentConteiner.*;

public class CategoryService {
    public void create(Category category){

        if (!chasking(category)){
            System.out.println(" Mazgi Categorya nomida xatolik bor ");
            return;
        }
        Category exsist = categoryRepository.getByCategory(category.getTitle());
        if (exsist!=null){
            System.out.println(" catgory  name  already exists");
            return;
        }

        category.setCreatedData(LocalDateTime.now());
        category.setVisible(true);
        int effectedRows = categoryRepository.save(category);
        if (effectedRows != 0){
            System.out.println("xechnarsa yaratilmadi ");
        }


    }

    public  boolean chasking(Category category ){
        if(category.getTitle()==null || category.getTitle().isBlank() || category.getTitle().trim().length()<=3){
            return false;
        }
        return true;
    }

}
