package by.vsu;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pckg.User;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Collection;

public class UserListServlet extends HttpServlet {

    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/lab6_db?useUnicode=true&characterEncoding=UTF-8";

    //public static final String URL = "jdbc:mysql://localhost:3306/lab6-1.0.war/login.html";
    public static final String USER = "root";
    public static final String PASSWORD = "root";

    @Override
    public void init() throws ServletException {
        try {
            Storage.init(DRIVER, URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            Collection<User> users = Storage.readAllUsers();
            req.setAttribute("users", users);
            getServletContext().getRequestDispatcher("/WEB-INF/jsp/users.jsp")
                    .forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String userIdParam = req.getParameter("userId");

        if (userIdParam == null || userIdParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/secure/users.html");
            return;
        }

        Integer userId = Integer.parseInt(userIdParam);

        try {
            if ("delete".equals(action)) {
                Storage.deleteUser(userId);
            } else if ("updateRole".equals(action)) {
                String newRole = req.getParameter("role");
                User user = Storage.readUserById(userId);
                if (user != null) {
                    user.setRole(newRole);
                    Storage.updateUser(user);
                }
            }
            resp.sendRedirect(req.getContextPath() + "/secure/users.html");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}