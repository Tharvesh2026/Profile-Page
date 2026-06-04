package intern.project.dao;

import intern.project.model.User;
import intern.project.util.DBConnection;
import intern.project.exception.DatabaseException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAOImpl implements UserDAO {

    @Override
    public void save(User user) throws DatabaseException {
        String sql = "INSERT INTO users (name, mailId, username, password) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getuname());
            ps.setString(4, user.getPassword());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to save user: " + user.getuname(), e);
        }
    }

    @Override
    public User findByUsername(String username) throws DatabaseException {
        String sql = "SELECT id, name, mailId, username, password FROM users WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                        rs.getString("username"),
                        rs.getString("mailId"),
                        rs.getString("password"),
                        rs.getString("name"),
                        rs.getInt("id")
                    );
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to query user by username: " + username, e);
        }
        return null;
    }

    @Override
    public User findByEmail(String email) throws DatabaseException {
        String sql = "SELECT id, name, mailId, username, password FROM users WHERE mailId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                        rs.getString("username"),
                        rs.getString("mailId"),
                        rs.getString("password"),
                        rs.getString("name"),
                        rs.getInt("id")
                    );
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to query user by email: " + email, e);
        }
        return null;
    }

    @Override
    public boolean existsByUsername(String username) throws DatabaseException {
        String sql = "SELECT 1 FROM users WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to check if username exists: " + username, e);
        }
    }

    @Override
    public boolean existsByEmail(String email) throws DatabaseException {
        String sql = "SELECT 1 FROM users WHERE mailId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to check if email exists: " + email, e);
        }
    }
}
