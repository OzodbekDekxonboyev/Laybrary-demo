package demo.uz.repository;

import demo.uz.dto.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

@Repository
public class CategoryRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    public Category getByCategory(String title){
        List<Category> categories = jdbcTemplate.query("select * from category where lower(title)=lower(?) and visible=true",
                this::mapCategory, title);
        return categories.isEmpty() ? null : categories.get(0);
    }

     public int save(Category category){
        String sql = "insert into category ( title , created_data,visible ) values (?,?,?)";
        return jdbcTemplate.update(sql, category.getTitle(), Timestamp.valueOf(category.getCreatedData()), category.isVisible());
    }

     public List<Category> getAll(){
        String sql = "select * from category where visible = true";
        return jdbcTemplate.query(sql + " order by title", this::mapCategory);
     }

     public int deleteCategory(Integer id  ){
         return jdbcTemplate.update("update category set visible = false where id=? and visible=true", id);
     }

     public Category getByid(Integer id){
         List<Category> categories = jdbcTemplate.query("select * from category where id=? and visible=true",
                 this::mapCategory, id);
         return categories.isEmpty() ? null : categories.get(0);
     }

     private Category mapCategory(ResultSet rs, int rowNum) throws SQLException {
         Category category = new Category();
         category.setId(rs.getInt("id"));
         category.setTitle(rs.getString("title"));
         Timestamp created = rs.getTimestamp("created_data");
         category.setCreatedData(created == null ? null : created.toLocalDateTime());
         category.setVisible(rs.getBoolean("visible"));
         return category;
     }
}
