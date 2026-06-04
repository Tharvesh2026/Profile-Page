package intern.project.service;

import intern.project.dto.SignupRequestDTO;
import intern.project.dto.LoginRequestDTO;
import intern.project.model.User;
import intern.project.exception.ApplicationException;

public interface AuthService {
    void register(SignupRequestDTO request) throws ApplicationException;
    User login(LoginRequestDTO request) throws ApplicationException;
}
