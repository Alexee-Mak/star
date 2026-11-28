package by.vsu;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pckg.Project;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;

public class ProjectEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String idParam = req.getParameter("id");
            if (idParam != null && !idParam.isEmpty()) {
                Integer id = Integer.parseInt(idParam);
                Project project = Storage.readProjectById(id);
                req.setAttribute("project", project);
            }
            getServletContext().getRequestDispatcher("/WEB-INF/jsp/projectEdit.jsp")
                    .forward(req, resp);
        } catch (NumberFormatException e) {
            // id не передан или некорректный — значит добавление нового проекта
            getServletContext().getRequestDispatcher("/WEB-INF/jsp/projectEdit.jsp")
                    .forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}