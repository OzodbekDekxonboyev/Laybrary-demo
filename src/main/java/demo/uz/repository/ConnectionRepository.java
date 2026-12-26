package demo.uz.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ConnectionRepository {
    private final JdbcTemplate jdbcTemplate;

    public ConnectionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean isAvailable() {
        Integer result = jdbcTemplate.queryForObject("select 1", Integer.class);
        return Integer.valueOf(1).equals(result);
    }
}
