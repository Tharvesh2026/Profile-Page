package intern.project.controller;

import intern.project.model.User;
import intern.project.util.JsonUtil;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws IOException {
        resp.setContentType("application/json");

        HttpSession session = req.getSession(false);

        if(session == null || session.getAttribute("user") == null) {

            resp.setStatus(401);
            Map<String, String> response = Map.of("status", "ERROR");
            JsonUtil.getMapper().writeValue(resp.getWriter(), response);
            return;
        }

        User user = (User) session.getAttribute("user");

        Map<String,Object> result = new HashMap<>();

        result.put("status","SUCCESS");
        result.put("id",user.getId());
        result.put("name",user.getName());
        result.put("username",user.getuname());
        result.put("email",user.getEmail());

        result.put("sessionId",session.getId());

        result.put("creationTime",new java.util.Date(session.getCreationTime()).toString());

        result.put("expiryTime",session.getAttribute("expiry").toString());

        result.put("expiresIn","5 minute(s)");

        JsonUtil.getMapper().writeValue(resp.getWriter(),result);
    }
}