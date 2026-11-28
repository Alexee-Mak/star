package by.vsu;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pckg.Project;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

public class ProjectSaveServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        Project project = new Project();

        String idParam = req.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                project.setId(Integer.parseInt(idParam));
            } catch (NumberFormatException e) {}
        }

        project.setName(req.getParameter("name"));
        project.setCustomer(req.getParameter("customer"));
        project.setStartDate(LocalDate.parse(req.getParameter("startDate")));
        project.setEndDate(LocalDate.parse(req.getParameter("endDate")));

        try {
            if (project.getId() == null) {
                Storage.createProject(project);
            } else {
                Storage.updateProject(project);
            }
            resp.sendRedirect(req.getContextPath() + "/secure/projects.html");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}