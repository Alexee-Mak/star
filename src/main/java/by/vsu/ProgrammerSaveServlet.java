package by.vsu;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pckg.Programmer;
import by.vsu.Storage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

public class ProgrammerSaveServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        Programmer programmer = new Programmer();

        String idParam = req.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                programmer.setId(Integer.parseInt(idParam));
            } catch (NumberFormatException e) {}
        }

        String projectIdParam = req.getParameter("projectId");
        if (projectIdParam != null && !projectIdParam.isEmpty()) {
            programmer.setProjectId(Integer.parseInt(projectIdParam));
        }

        programmer.setLastName(req.getParameter("lastName"));
        programmer.setFirstName(req.getParameter("firstName"));
        programmer.setMiddleName(req.getParameter("middleName"));
        programmer.setPrRole(req.getParameter("prRole"));
        programmer.setStartDate(LocalDate.parse(req.getParameter("startDate")));
        programmer.setEndDate(LocalDate.parse(req.getParameter("endDate")));
        programmer.setMoney(Double.parseDouble(req.getParameter("money")));
        programmer.setFullTime("on".equals(req.getParameter("fullTime")));

        try {
            if (programmer.getId() == null) {
                Storage.createProgrammer(programmer);
            } else {
                Storage.updateProgrammer(programmer);
            }

            String redirectProjectId = req.getParameter("redirectProjectId");
            if (redirectProjectId != null && !redirectProjectId.isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/secure/programmers.html?projectId=" + redirectProjectId);
            } else {
                resp.sendRedirect(req.getContextPath() + "/secure/programmers.html");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}