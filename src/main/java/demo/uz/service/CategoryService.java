package demo.uz.service;


import demo.uz.dto.Category;
import demo.uz.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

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
        if (effectedRows != 1){
            System.out.println("xechnarsa yaratilmadi ");
        }


    }

    public boolean chasking(Category category) {
        if(category.getTitle() == null || category.getTitle().isBlank() || category.getTitle().trim().length()<=3){
            return false;
        }
        return true;
    }

    public void List() {
        List<Category> categoryList = categoryRepository.getAll();
        for(Category category : categoryList){
            System.out.println(category.getId()+" "+ category.getTitle()+" "+category.getCreatedData());
        }
    }

    public void delete(Integer id) {
        int effectedRows =  categoryRepository.deleteCategory(id);
        if(effectedRows!=0){
            System.out.println("MUofaqiyatli o'chirildi ");
        }else {
            System.out.println(" delet qilinmadi ");
        }
    }

    public void setCategoryRepository(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
}
