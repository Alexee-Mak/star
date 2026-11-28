package by.vsu;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;

public class ProjectDeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String[] ids = req.getParameterValues("id");
        if (ids != null) {
            for (String id : ids) {
                try {
                    Storage.deleteProject(Integer.parseInt(id));
                } catch (NumberFormatException e) {
                    // игнорируем
                } catch (SQLException e) {
                    throw new ServletException(e);
                }
            }
        }
        resp.sendRedirect(req.getContextPath() + "/secure/projects.html");
    }
}