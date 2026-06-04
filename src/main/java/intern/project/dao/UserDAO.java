package intern.project.dao;

import intern.project.model.User;

public interface UserDAO {

    boolean saveUser(User user);

    User login(String username,String password);

    boolean userExists(String username);
}