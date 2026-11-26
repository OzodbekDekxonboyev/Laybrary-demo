package demo.uz.repository;

import demo.uz.conteiner.ComponentConteiner;
import demo.uz.dto.Category;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;

import static demo.uz.conteiner.ComponentConteiner.category;

public class CategoryRepository {
    public Category getByCategory(String title){
        String sql = "select * from category where title = ?";
        Connection connection = ConnectionRepository.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,title);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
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
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select * from category where visible = true");
            while (resultSet.next()){
                ComponentConteiner.category.setId(resultSet.getInt("id"));
                ComponentConteiner.category.setTitle(resultSet.getString("title"));
                ComponentConteiner.category.setCreatedData(resultSet.getTimestamp("created_data").toLocalDateTime());
                ComponentConteiner.category.setVisible(resultSet.getBoolean("visible"));
                categoryList.add(category);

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
        return categoryList;

    }
}
