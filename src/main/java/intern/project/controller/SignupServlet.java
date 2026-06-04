package intern.project.controller;

import intern.project.dto.SignupRequestDTO;
import intern.project.dto.SignupResponseDTO;
import intern.project.service.AuthService;
import intern.project.service.AuthServiceImpl;
import intern.project.exception.ValidationException;
import intern.project.exception.DatabaseException;
import intern.project.util.JsonUtil;
import intern.project.audit.AuditService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {
    private final AuthService authService = new AuthServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        SignupResponseDTO responseDTO = new SignupResponseDTO();

        try {
            SignupRequestDTO signupReq = JsonUtil.readValue(request.getInputStream(), SignupRequestDTO.class);
            authService.register(signupReq);
            
            // Log audit event
            AuditService.logEvent("USER_REGISTERED", "username=" + signupReq.getUsername());

            responseDTO.setStatus("SUCCESS");
            responseDTO.setMessage("Registration Successful");
            response.setStatus(HttpServletResponse.SC_OK);
        } catch (ValidationException e) {
            responseDTO.setStatus("FAILED");
            responseDTO.setMessage(e.getMessage());
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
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
