package demo.uz.repository;

import demo.uz.dto.Category;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;

@Repository
public class CategoryRepository {

    public Category getByCategory(String title){
        String sql = "select * from category where title = ?";
        Connection connection = ConnectionRepository.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,title);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                Category category=new Category();
                category.setId(resultSet.getInt("id"));
                category.setTitle(resultSet.getString("title"));
                category.setCreatedData(resultSet.getTimestamp("created_data").toLocalDateTime());
                category.setVisible(resultSet.getBoolean("visible"));
                return category;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }

     public int save(Category category){
        int effectedRows ;
        String sql = "insert into category ( title , created_data,visible ) values (?,?,?)";
        Connection connection = ConnectionRepository.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,category.getTitle());
            preparedStatement.setTimestamp(2,Timestamp.valueOf(category.getCreatedData()));
            preparedStatement.setBoolean(3,category.isVisible());
            effectedRows = preparedStatement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return effectedRows;
    }

     public List<Category> getAll(){
        Connection connection = ConnectionRepository.getConnection();
        List<Category> categoryList = new LinkedList<>();

        try {
            PreparedStatement preparedStatement=connection.prepareStatement("select * from category where visible = true");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){

                Category category = new Category();
                category.setId(resultSet.getInt("id"));
                category.setTitle(resultSet.getString("title"));
                category.setCreatedData(resultSet.getTimestamp("created_data").toLocalDateTime());
                category.setVisible(resultSet.getBoolean("visible"));
                categoryList.add(category);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return categoryList;

     }

     public int deleteCategory(Integer id  ){
         Connection connection = ConnectionRepository.getConnection();
         try {
             String sql = "update category set visible = false where id= ?";
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             preparedStatement.setInt(1,id);
             int effectedRows = preparedStatement.executeUpdate();
             return effectedRows;

         } catch (SQLException e) {
             throw new RuntimeException(e);
         }finally {
             try {
                 connection.close();
             } catch (SQLException e) {
                 throw new RuntimeException(e);
             }
         }

     }

     public Category getByid(Integer id){
         Connection connection = ConnectionRepository.getConnection();
         String sql = " select * from category where  id=?";
         try {
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             preparedStatement.setInt(1,id);
             ResultSet resultSet = preparedStatement.executeQuery();
             while (resultSet.next()){
                 Category category = new Category();
                 category.setId(resultSet.getInt("id"));
                 category.setTitle(resultSet.getString("title"));
                 category.setCreatedData(resultSet.getTimestamp("created_data").toLocalDateTime());
                 category.setVisible(resultSet.getBoolean("visible"));

                 return category;
             }
         } catch (SQLException e) {
             throw new RuntimeException(e);
         }
         return null;
     }
}
