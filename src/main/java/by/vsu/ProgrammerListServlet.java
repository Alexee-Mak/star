package by.vsu;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pckg.Programmer;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Collection;

public class ProgrammerListServlet extends HttpServlet {

    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/lab6_db?useUnicode=true&characterEncoding=UTF-8";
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
            String projectIdParam = req.getParameter("projectId");
            Collection<Programmer> programmers;

            if (projectIdParam != null && !projectIdParam.isEmpty()) {
                Integer projectId = Integer.parseInt(projectIdParam);
                programmers = Storage.readProgrammersByProject(projectId);
                req.setAttribute("projectId", projectId);
            } else {
                programmers = Storage.readAllProgrammers();
            }

            req.setAttribute("programmers", programmers);
            getServletContext().getRequestDispatcher("/WEB-INF/jsp/programmers.jsp").forward(req, resp);
        } catch (NumberFormatException | SQLException e) {
            throw new ServletException(e);
        }
    }
}