package demo.uz.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
@Repository
public class TableRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createdTable(){
        String profile  = "create table if not exists profile(" +
                " id serial primary key, " +
                "name varchar(25) not null, " +
                "surname varchar(25) not null, " +
                "login varchar(25) not null unique," +
                "password varchar(35) not null," +
                "phone varchar(12) not null," +
                "status varchar(15) not null," +
                "role varchar(15) not null," +
                "created_data timestamp  default now())";
        executeTable(profile);

        String category = "create table if not exists category(" +
                "id serial primary key " +
                ", title varchar(25)," +
                "created_data timestamp default now()," +
                "visible boolean default true)";
        executeTable(category);

        String book = "create table if not exists book (" +
                "id serial primary key ," +
                "title varchar(25) not null ," +
                "author varchar(25) not null ," +
                "category_id int not null ," +
                "publish_data date ," +
                "available_day int ," +
                "created_data timestamp default now()," +
                "visible boolean default true ," +
                "constraint fk_category_id foreign key (category_id )references category(id))";
        executeTable(book);


    }
    public  void executeTable(String sql){
//        Connection connection = ConnectionRepository.getConnection();
//        try {
//            Statement statement = connection.createStatement();
//            statement.executeUpdate(sql);
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }finally {
//            try {
//                connection.close();
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//
//        }
        jdbcTemplate.update(sql);
    }
}
