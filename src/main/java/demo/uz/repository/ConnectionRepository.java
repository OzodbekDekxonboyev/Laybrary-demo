package demo.uz.repository;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
@Repository
public class ConnectionRepository {

    public  static Connection getConnection(){
        try {
            return DriverManager.getConnection(setting("DB_URL", "jdbc:postgresql://localhost:5432/library_db"),
                    setting("DB_USERNAME", "postgres"), setting("DB_PASSWORD", ""));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
