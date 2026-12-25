package demo.uz.repository;

import demo.uz.dto.Book;
import demo.uz.dto.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;
@Repository
public class BookRepostry {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(Book book){
        int effectedRows ;
        String sql = "insert into book ( title ,  author, category_id , publish_data , available_day , created_data,visible ) values " +
                "(?,?,?,?,?,?,?)";
        Connection connection = ConnectionRepository.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,book.getTitle());
            preparedStatement.setString(2, book.getAuthor());
            preparedStatement.setInt(3,book.getCategoryId());
            preparedStatement.setDate(4, Date.valueOf(book.getPublishDate()));
            preparedStatement.setInt(5,book.getAvailableDay());
            preparedStatement.setTimestamp(6,Timestamp.valueOf(book.getCreatedDate()));
            preparedStatement.setBoolean(7,book.getisVisible());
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

    public List<Book> getAll(){
        Connection connection = ConnectionRepository.getConnection();
        List<Book>  bookList = new LinkedList<>();
        String sql = "select b.*, c.title as category_name " +
                " from book as b  " +
                " inner join category as c on  c.id=b.category_id " +
                " where b.visible = true order by b. id asc ";
        try {
            PreparedStatement preparedStatement=connection.prepareStatement("select b.*, c.title as category_name " +
                    " from book as b  " +
                    " inner join category as c on  c.id=b.category_id " +
                    " where b.visible = true order by b. id asc ");

            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Book book = new Book();
                book.setId(resultSet.getInt("id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setLocalDate(resultSet.getDate("publish_data").toLocalDate());
                book.setAvailableDay(resultSet.getInt("available_day"));
                book.setCreatedDate(resultSet.getTimestamp("created_data").toLocalDateTime());
                book.setVisible(resultSet.getBoolean("visible"));

                Category category = new Category();
                category.setId(resultSet.getInt("category_id"));
                category.setTitle(resultSet.getString("category_name"));
                book.setCategory(category);

                bookList.add(book);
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
        return bookList;

    }

    public List<Book> search(String query){

        Connection connection = ConnectionRepository.getConnection();
        List<Book> bookList = new LinkedList<>();
        try {
            PreparedStatement preparedStatement=connection.prepareStatement("select b.*, c.title as category_name " +
                    " from book as b  " +
                    " inner join category as c on  c.id=b.category_id  " +
                    " where lower(title) like ? or lower(author) like ? and " +
                    " b.visible = true order by b. id asc ");
            String title = "%"+query.toLowerCase()+"%";
            preparedStatement.setString(1,title);
            preparedStatement.setString(2,title);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Book book = new Book();
                book.setId(resultSet.getInt("id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setLocalDate(resultSet.getDate("publish_data").toLocalDate());
                book.setAvailableDay(resultSet.getInt("available_day"));
                book.setCreatedDate(resultSet.getTimestamp("created_data").toLocalDateTime());
                book.setVisible(resultSet.getBoolean("visible"));
//                book.setCategoryId(resultSet.getInt("category_id"));

                Category category = new Category();
                category.setId(resultSet.getInt("category_id"));
                category.setTitle(resultSet.getString("category_name"));
                book.setCategory(category);

                bookList.add(book);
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
        return bookList;

    }
}

