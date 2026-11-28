package by.vsu;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pckg.Programmer;
import pckg.Project;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Collection;

public class ProgrammerEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            // Список проектов для выпадающего списка
            Collection<Project> projects = Storage.readAllProjects();
            req.setAttribute("projects", projects);

            String idParam = req.getParameter("id");
            if (idParam != null && !idParam.isEmpty()) {
                Integer id = Integer.parseInt(idParam);
                Programmer programmer = Storage.readProgrammerById(id);
                req.setAttribute("programmer", programmer);
            }

            String projectIdParam = req.getParameter("projectId");
            if (projectIdParam != null && !projectIdParam.isEmpty()) {
                req.setAttribute("presetProjectId", Integer.parseInt(projectIdParam));
            }

            getServletContext().getRequestDispatcher("/WEB-INF/jsp/programmerEdit.jsp")
                    .forward(req, resp);
        } catch (NumberFormatException | SQLException e) {
            throw new ServletException(e);
        }
    }
}