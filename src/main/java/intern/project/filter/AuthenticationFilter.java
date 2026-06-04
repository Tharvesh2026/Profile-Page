package intern.project.filter;

import intern.project.dto.ErrorResponseDTO;
import intern.project.util.JsonUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {"/profile", "/profile.jsp"})
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        HttpSession session = httpRequest.getSession(false);
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);

        if (!isLoggedIn) {
            String uri = httpRequest.getRequestURI();
            if (uri.endsWith("/profile.jsp")) {
                // Redirect page request to login.jsp
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
            } else {
                // Return 401 JSON for AJAX API request
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                httpResponse.setContentType("application/json");
                httpResponse.setCharacterEncoding("UTF-8");
                ErrorResponseDTO errorResponse = new ErrorResponseDTO("FAILED", "Unauthorized. Please log in.");
                JsonUtil.writeValue(httpResponse.getWriter(), errorResponse);
            }
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
