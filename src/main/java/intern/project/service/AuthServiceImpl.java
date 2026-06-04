package intern.project.service;

import intern.project.dao.UserDAO;
import intern.project.dao.UserDAOImpl;
import intern.project.dto.SignupRequestDTO;
import intern.project.dto.LoginRequestDTO;
import intern.project.model.User;
import intern.project.exception.ApplicationException;
import intern.project.exception.ValidationException;
import intern.project.exception.AuthenticationException;

public class AuthServiceImpl implements AuthService {
    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    public void register(SignupRequestDTO request) throws ApplicationException {
        if (request == null) {
            throw new ValidationException("Request body is missing");
        }
        
        String name = request.getName();
        String email = request.getEmail();
        String username = request.getUsername();
        String password = request.getPassword();

        if (name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            throw new ValidationException("All fields are mandatory");
        }

        name = name.trim();
        email = email.trim();
        username = username.trim();

        if (userDAO.existsByUsername(username)) {
            throw new ValidationException("Username Already Exists");
        }

        if (userDAO.existsByEmail(email)) {
            throw new ValidationException("Email Already Exists");
        }

        User user = new User(username, email, password, name);
        userDAO.save(user);
    }

    @Override
    public User login(LoginRequestDTO request) throws ApplicationException {
        if (request == null) {
            throw new ValidationException("Request body is missing");
        }

        String username = request.getUsername();
        String password = request.getPassword();

        if (username == null || username.trim().isEmpty() ||
            password == null || password.isEmpty()) {
            throw new ValidationException("Username and Password are required");
        }

        username = username.trim();

        User user = userDAO.findByUsername(username);
        if (user == null || !user.getPassword().equals(password)) {
            throw new AuthenticationException("Invalid Username or Password");
        }

        return user;
    }
}
