package by.vsu;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;

public class ProgrammerDeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String[] ids = req.getParameterValues("id");
        String projectId = req.getParameter("projectId");

        if (ids != null) {
            for (String id : ids) {
                try {
                    Storage.deleteProgrammer(Integer.parseInt(id));
                } catch (NumberFormatException e) {
                    // игнорируем
                } catch (SQLException e) {
                    throw new ServletException(e);
                }
            }
        }

        if (projectId != null && !projectId.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/secure/programmers.html?projectId=" + projectId);
        } else {
            resp.sendRedirect(req.getContextPath() + "/secure/programmers.html");
        }
    }
}