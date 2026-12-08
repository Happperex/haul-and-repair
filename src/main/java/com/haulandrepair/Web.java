package com.haulandrepair;

import java.security.SecureRandom;
import java.util.HexFormat;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class Web {
    /** Escape user text before printing it in HTML (stops XSS). */
    public static String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }

    /** Secret token put in every form so other websites can't submit it for the user (CSRF). */
    public static String csrf(HttpSession s) {
        String t = (String) s.getAttribute("csrf");
        if (t == null) {
            byte[] b = new byte[16];
            new SecureRandom().nextBytes(b);
            t = HexFormat.of().formatHex(b);
            s.setAttribute("csrf", t);
        }
        return t;
    }

    public static boolean csrfOk(HttpServletRequest r) {
        HttpSession s = r.getSession(false);
        String t = r.getParameter("csrf");
        return s != null && t != null && t.equals(s.getAttribute("csrf"));
    }
}
