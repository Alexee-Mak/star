package by.vsu;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pckg.Project;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Collection;

public class ProjectListServlet extends HttpServlet {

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
            Collection<Project> projects = Storage.readAllProjects();
            req.setAttribute("projects", projects);
            getServletContext().getRequestDispatcher("/WEB-INF/jsp/projects.jsp")
                    .forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}