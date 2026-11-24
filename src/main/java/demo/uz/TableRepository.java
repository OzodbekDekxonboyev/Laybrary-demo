package demo.uz;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.*;
import java.util.Calendar;

public class TableRepository {
    public void createdTable(){
        String sql = "create table if not exists profile(" +
                " id serial primary key, " +
                "name varchar(25) not null, " +
                "surname varchar(25) not null, " +
                "login varchar(25) not null unique," +
                "password varchar(35) not null," +
                "phone varchar(12) not null," +
                "status varchar(15) not null," +
                "role varchar(15) not null," +
                "created_data timestamp  default now())";

        try {
            Connection connection = DataUtill.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.executeUpdate();

            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
