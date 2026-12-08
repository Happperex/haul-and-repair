package com.haulandrepair;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;

/** Sends anyone who is not logged in to the login page. Add more URLs to protect here. */
@WebFilter("/dashboard")
public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpSession s = ((HttpServletRequest) req).getSession(false);
        if (s == null || s.getAttribute("user") == null) {
            ((HttpServletResponse) res).sendRedirect("login");
            return;
        }
        chain.doFilter(req, res);
    }
}
