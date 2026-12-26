package demo.uz.repository;

import demo.uz.dto.Profile;
import demo.uz.enums.ProfileRole;
import demo.uz.enums.ProfileStatus;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
@Repository
public class ProfileRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public Profile getByLogin(String login ){
        List<Profile> profiles = jdbcTemplate.query("select * from profile where lower(login)=lower(?)",
                this::mapProfile, login);
        return profiles.isEmpty() ? null : profiles.get(0);
    }

    public int created(Profile profile){
        String sql = " insert into profile(name,surname,login,password,phone ,status,role,created_data) values(?,?,?,?,?,?,?,?) ";
        return jdbcTemplate.update(sql, profile.getName(), profile.getSurname(), profile.getLogin(),
                profile.getPassword(), profile.getPhone(), profile.getStatus().name(), profile.getRole().name(),
                Timestamp.valueOf(profile.getCreatedData()));
    }

    public Profile getById(Integer id) {
        List<Profile> profiles = jdbcTemplate.query("select * from profile where id=?", this::mapProfile, id);
        return profiles.isEmpty() ? null : profiles.get(0);
    }

    public List<Profile> listAll() {
        return jdbcTemplate.query("select * from profile order by role, surname, name", this::mapProfile);
    }

    public List<Profile> listByRole(ProfileRole role) {
        return jdbcTemplate.query("select * from profile where role=? order by surname, name",
                this::mapProfile, role.name());
    }

    public int updateStatus(Integer id, ProfileStatus status) {
        return jdbcTemplate.update("update profile set status=? where id=?", status.name(), id);
    }

    public int updatePassword(Integer id, String passwordHash) {
        return jdbcTemplate.update("update profile set password=? where id=?", passwordHash, id);
    }

    private Profile mapProfile(ResultSet rs, int rowNum) throws SQLException {
        Profile profile = new Profile();
        profile.setId(rs.getInt("id"));
        profile.setName(rs.getString("name"));
        profile.setSurname(rs.getString("surname"));
        profile.setLogin(rs.getString("login"));
        profile.setPassword(rs.getString("password"));
        profile.setPhone(rs.getString("phone"));
        profile.setStatus(ProfileStatus.valueOf(rs.getString("status")));
        profile.setRole(ProfileRole.valueOf(rs.getString("role")));
        Timestamp created = rs.getTimestamp("created_data");
        profile.setCreatedData(created == null ? null : created.toLocalDateTime());
        return profile;
    }
}
