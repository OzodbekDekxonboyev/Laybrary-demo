package demo.uz.service;


import demo.uz.dto.Category;
import demo.uz.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public boolean create(Category category){

        if (!chasking(category)){
            System.out.println("Kategoriya nomi 3-100 belgi bo'lishi kerak.");
            return false;
        }
        category.setTitle(category.getTitle().trim());
        Category exsist = categoryRepository.getByCategory(category.getTitle());
        if (exsist!=null){
            System.out.println("Bunday kategoriya nomi allaqachon mavjud.");
            return false;
        }

        category.setCreatedData(LocalDateTime.now());
        category.setVisible(true);
        try {
            int effectedRows = categoryRepository.save(category);
            System.out.println(effectedRows == 1 ? "Kategoriya yaratildi." : "Kategoriya yaratilmadi.");
            return effectedRows == 1;
        } catch (DataIntegrityViolationException e) {
            System.out.println("Bu kategoriya nomi allaqachon mavjud.");
            return false;
        }


    }

    public boolean chasking(Category category) {
        if(category == null || category.getTitle() == null || category.getTitle().isBlank()
                || category.getTitle().trim().length()<3 || category.getTitle().trim().length()>100){
            return false;
        }
        return true;
    }

    public List<Category> getAll() {
        return categoryRepository.getAll();
    }

    public Category getById(Integer id) {
        return categoryRepository.getByid(id);
    }

    public void List() {
        List<Category> categoryList = getAll();
        if (categoryList.isEmpty()) {
            System.out.println("Kategoriyalar topilmadi.");
            return;
        }
        for(Category category : categoryList){
            System.out.println(category.getId()+" "+ category.getTitle()+" "+category.getCreatedData());
        }
    }

    public boolean delete(Integer id) {
        int effectedRows =  categoryRepository.deleteCategory(id);
        if(effectedRows!=0){
            System.out.println("Kategoriya katalogdan olib tashlandi.");
        }else {
            System.out.println("Faol kategoriya topilmadi.");
        }
        return effectedRows != 0;
    }

    public void setCategoryRepository(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
}
