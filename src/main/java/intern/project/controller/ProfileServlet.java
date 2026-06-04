package intern.project.controller;

import intern.project.dto.ProfileResponseDTO;
import intern.project.model.User;
import intern.project.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("{\"status\":\"FAILED\",\"message\":\"Unauthorized\"}");
            return;
        }

        User user = (User) session.getAttribute("user");

        // Calculate remaining session time in minutes
        long currentTimeMs = System.currentTimeMillis();
        long lastAccessedTimeMs = session.getLastAccessedTime();
        long maxInactiveIntervalSec = session.getMaxInactiveInterval();
        
        long expiryTimeMs = lastAccessedTimeMs + (maxInactiveIntervalSec * 1000L);
        long remainingTimeMs = expiryTimeMs - currentTimeMs;
        
        // Round up to nearest minute
        long remainingMinutes = Math.max(0, (remainingTimeMs + 59999) / 60000);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String creationTime = sdf.format(new Date(session.getCreationTime()));
        String expiryTime = sdf.format(new Date(expiryTimeMs));

        ProfileResponseDTO profileResponse = new ProfileResponseDTO(
            "SUCCESS",
            user.getId(),
            user.getName(),
            user.getuname(),
            user.getEmail(),
            session.getId(),
            creationTime,
            expiryTime,
            remainingMinutes + " Minutes"
        );

        response.setStatus(HttpServletResponse.SC_OK);
        JsonUtil.writeValue(response.getWriter(), profileResponse);
    }
}
