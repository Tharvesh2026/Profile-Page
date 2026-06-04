package intern.project.controller;

import com.fasterxml.jackson.databind.JsonNode;
import intern.project.dao.UserDAOImpl;
import intern.project.model.User;
import intern.project.util.JsonUtil;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.util.Map;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    private final UserDAOImpl dao =
            new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws IOException {
        resp.setContentType("application/json");

        JsonNode json = JsonUtil.getMapper().readTree(req.getReader());

        String name = json.get("name").asText();
        String email = json.get("email").asText();
        String username = json.get("username").asText();
        String password = json.get("password").asText();

        if(dao.userExists(username)) {
            resp.setStatus(400);
            JsonUtil.getMapper().writeValue(
                    resp.getWriter(),
                    Map.of(
                            "status","ERROR",
                            "message","Username already exists"
                    )
            );
            return;
        }

        User user = new User(
                        username,
                        email,
                        password,
                        name
                );

        boolean success = dao.saveUser(user);

        String status = success ? "SUCCESS" : "ERROR";
        Map<String, String> response = Map.of("status", status);
        JsonUtil.getMapper().writeValue(resp.getWriter(), response);
    }
}