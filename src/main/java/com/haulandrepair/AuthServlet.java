package com.haulandrepair;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(urlPatterns = { "/login", "/register", "/logout" })
public class AuthServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        HttpSession s = req.getSession(false);
        if (path.equals("/logout")) {
            if (s != null) s.invalidate();
            resp.sendRedirect("index.html");
        } else if (s != null && s.getAttribute("user") != null) {
            resp.sendRedirect("dashboard");           // already logged in
        } else {
            show(req, resp, path);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String path = req.getServletPath();
        if (!Web.csrfOk(req)) { fail(req, resp, path, "Session expired. Please try again."); return; }

        String email = trim(req.getParameter("email"));
        String password = req.getParameter("password") == null ? "" : req.getParameter("password");

        if (path.equals("/login")) {
            String name = UserStore.login(email, password);
            if (name == null) { fail(req, resp, path, "Invalid email or password."); return; }
            req.changeSessionId();                      // new session id after login (stops session fixation)
            HttpSession s = req.getSession();
            s.setAttribute("user", name);
            s.setAttribute("email", email.toLowerCase());
            resp.sendRedirect("dashboard");
        } else if (path.equals("/register")) {
            String name = trim(req.getParameter("name"));
            if (name.isEmpty() || name.length() > 60) { fail(req, resp, path, "Please enter your name."); return; }
            if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$") || email.length() > 100) { fail(req, resp, path, "Please enter a valid email."); return; }
            if (password.length() < 8) { fail(req, resp, path, "Password must be at least 8 characters."); return; }
            if (!UserStore.register(name, email, password)) { fail(req, resp, path, "That email is already registered."); return; }
            resp.sendRedirect("login?registered=1");
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void fail(HttpServletRequest req, HttpServletResponse resp, String path, String msg) throws ServletException, IOException {
        req.setAttribute("error", msg);
        show(req, resp, path);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp, String path) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/" + (path.equals("/register") ? "register" : "login") + ".jsp").forward(req, resp);
    }

    private static String trim(String s) { return s == null ? "" : s.trim(); }
}
