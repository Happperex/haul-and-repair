package com.haulandrepair;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = (String) req.getSession().getAttribute("email");
        req.setAttribute("requests", RepairStore.forUser(email));
        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String device = req.getParameter("device") == null ? "" : req.getParameter("device").trim();
        String issue = req.getParameter("issue") == null ? "" : req.getParameter("issue").trim();
        if (Web.csrfOk(req) && !device.isEmpty() && device.length() <= 80 && !issue.isEmpty() && issue.length() <= 300) {
            RepairStore.add((String) req.getSession().getAttribute("email"), device, issue);
        }
        resp.sendRedirect("dashboard");
    }
}
