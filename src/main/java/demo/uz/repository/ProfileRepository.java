package demo.uz.repository;

import demo.uz.Profile;
import demo.uz.enums.ProfileRole;
import demo.uz.enums.ProfileStatus;

import java.sql.*;

public class ProfileRepository {
    Connection connection = ConnectionRepository.getConnection();
    public Profile getByLogin(String login ){
        String sql = "select * from profile where login=?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,login);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                Profile profile = new Profile();
                profile.setId(resultSet.getInt("id"));
                profile.setName(resultSet.getString("name"));
                profile.setSurname(resultSet.getString("surname"));
                profile.setLogin(resultSet.getString("login"));
                profile.setPassword(resultSet.getString("password"));
                profile.setPhone(resultSet.getString("phone"));
                profile.setStatus(ProfileStatus.valueOf(resultSet.getString("status")));
                profile.setRole(ProfileRole.valueOf(resultSet.getString("role")));
                profile.setCreatedData(resultSet.getTimestamp("created_data").toLocalDateTime());

                return profile;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        }
        return null;
    }
    public int created(Profile profile){
        String sql = " insert into profile(name,surname,login,password,phone ,status,role,created_data) values(?,?,?,?,?,?,?,?) ";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,profile.getName());
            preparedStatement.setString(2,profile.getSurname());
            preparedStatement.setString(3,profile.getLogin());
            preparedStatement.setString(4,profile.getPassword());
            preparedStatement.setString(5,profile.getPhone());
            preparedStatement.setString(6,profile.getStatus().name());
            preparedStatement.setString(7,profile.getRole().name());
            preparedStatement.setTimestamp(8, Timestamp.valueOf(profile.getCreatedData()));
            int effectedRows =  preparedStatement.executeUpdate();
            return effectedRows;
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return 0;
    }


}
