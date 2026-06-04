package intern.project.dao;

import intern.project.model.User;
import intern.project.exception.DatabaseException;

public interface UserDAO {
    void save(User user) throws DatabaseException;
    User findByUsername(String username) throws DatabaseException;
    User findByEmail(String email) throws DatabaseException;
    boolean existsByUsername(String username) throws DatabaseException;
    boolean existsByEmail(String email) throws DatabaseException;
}
