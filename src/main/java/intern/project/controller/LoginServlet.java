package intern.project.controller;

import intern.project.dto.LoginRequestDTO;
import intern.project.dto.LoginResponseDTO;
import intern.project.model.User;
import intern.project.service.AuthService;
import intern.project.service.AuthServiceImpl;
import intern.project.exception.ValidationException;
import intern.project.exception.AuthenticationException;
import intern.project.exception.DatabaseException;
import intern.project.util.JsonUtil;
import intern.project.audit.AuditService;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final AuthService authService = new AuthServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        LoginResponseDTO responseDTO = new LoginResponseDTO();
        LoginRequestDTO loginReq = null;

        try {
            loginReq = JsonUtil.readValue(request.getInputStream(), LoginRequestDTO.class);
            User user = authService.login(loginReq);
            
            // Create HTTP Session
            HttpSession session = request.getSession(true);
            session.setAttribute("user", user);
            
            // Log audit event
            AuditService.logEvent("LOGIN_SUCCESS", "username=" + user.getuname());

            responseDTO.setStatus("SUCCESS");
            responseDTO.setMessage("Login Successful");
            response.setStatus(HttpServletResponse.SC_OK);
        } catch (ValidationException e) {
            responseDTO.setStatus("FAILED");
            responseDTO.setMessage(e.getMessage());
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        } catch (AuthenticationException e) {
            String username = (loginReq != null) ? loginReq.getUsername() : "unknown";
            AuditService.logEvent("LOGIN_FAILED", "username=" + username);
            
            responseDTO.setStatus("FAILED");
            responseDTO.setMessage(e.getMessage());
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        } catch (DatabaseException e) {
            responseDTO.setStatus("FAILED");
            responseDTO.setMessage("Database error occurred: " + e.getMessage());
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        } catch (Exception e) {
            responseDTO.setStatus("FAILED");
            responseDTO.setMessage("An unexpected error occurred: " + e.getMessage());
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }

        JsonUtil.writeValue(response.getWriter(), responseDTO);
    }
}
