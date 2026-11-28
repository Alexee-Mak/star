package by.vsu;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pckg.User;

import java.io.IOException;

public class AuthFilter implements Filter {



    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String path = req.getRequestURI();

        if (path.contains("/login.html") || path.contains("/register.html") ) {
            chain.doFilter(request, response);
            return;
        }


        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        User user = (User) session.getAttribute("user");
        String role = user.getRole();

        if (path.contains("/users.html") && !"ADMIN".equals(role)) {
            resp.sendRedirect(req.getContextPath() + "/secure/projects.html");
            return;
        }

        if ((path.contains("/projectEdit") || path.contains("/projectSave") ||
                path.contains("/projectDelete") || path.contains("/programmerEdit") ||
                path.contains("/programmerSave") || path.contains("/programmerDelete")) &&
                !"MANAGER".equals(role) && !"ADMIN".equals(role)) {
            resp.sendRedirect(req.getContextPath() + "/secure/projects.html");
            return;
        }

        chain.doFilter(request, response);
    }
    @Override
    public void destroy() {}
}