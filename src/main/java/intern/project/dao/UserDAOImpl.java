package intern.project.dao;

import intern.project.model.User;
import intern.project.util.DBConnection;

import java.sql.*;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean saveUser(User user) {

        String sql =
                "INSERT INTO users(name,mailId,username,password) VALUES(?,?,?,?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setString(1,user.getName());
            ps.setString(2,user.getEmail());
            ps.setString(3,user.getuname());
            ps.setString(4,user.getPassword());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public User login(String username,
                      String password) {

        String sql =
                "SELECT * FROM users WHERE username=? AND password=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setString(1,username);
            ps.setString(2,password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                return new User(
                        rs.getString("username"),
                        rs.getString("mailId"),
                        rs.getString("password"),
                        rs.getString("name"),
                        rs.getInt("id")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean userExists(String username) {

        String sql = "SELECT id FROM users WHERE username=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps =con.prepareStatement(sql)) {
            ps.setString(1,username);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch(Exception e) {
            e.printStackTrace();
        }
        
        return false;
    }
}