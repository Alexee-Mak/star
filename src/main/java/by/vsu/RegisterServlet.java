package by.vsu;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pckg.User;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;

public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        getServletContext().getRequestDispatcher("/WEB-INF/jsp/register.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        // Валидация
        if (login == null || password == null || login.trim().isEmpty() || password.trim().isEmpty()) {
            req.setAttribute("error", "Заполните все поля");
            getServletContext().getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
            return;
        }

        if (!password.equals(confirmPassword)) {
            req.setAttribute("error", "Пароли не совпадают");
            getServletContext().getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
            return;
        }

        try {
            User existing = Storage.findUserByLogin(login);
            if (existing != null) {
                req.setAttribute("error", "Пользователь с таким логином уже существует");
                getServletContext().getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
                return;
            }

            User newUser = new User();
            newUser.setLogin(login);
            newUser.setPassword(password);
            newUser.setRole("USER");  // по умолчанию обычный пользователь

            Storage.createUser(newUser);

            resp.sendRedirect(req.getContextPath() + "/login.html");

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}