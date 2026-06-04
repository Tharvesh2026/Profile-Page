package intern.project.controller;

import com.fasterxml.jackson.databind.JsonNode;
import intern.project.dao.UserDAOImpl;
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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDAOImpl dao =
            new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws IOException {

        resp.setContentType("application/json");

        JsonNode json = JsonUtil.getMapper().readTree(req.getReader());

        String username = json.get("username").asText();

        String password = json.get("password").asText();

        User user = dao.login(username,password);

        if(user == null) {

            resp.setStatus(401);

            Map<String, String> map = new HashMap<>();
            map.put("status", "ERROR");
            map.put("message", "Invalid Username or Password");

            JsonUtil.getMapper().writeValue(resp.getWriter(), map);
            return;
        }

        HttpSession session = req.getSession(true);

        session.setAttribute("user",user);

        session.setAttribute("expiry",LocalDateTime.now().plusMinutes(5));

        session.setMaxInactiveInterval(300);

        Map<String, String> map = new HashMap<>();
        map.put("status", "SUCCESS");

        JsonUtil.getMapper().writeValue(resp.getWriter(), map);
    }
}