package com.feedback;
import jakarta.servlet.http.*;
public class Security {
  public static boolean admin(HttpServletRequest r) {
    HttpSession s=r.getSession(false); return s!=null && Boolean.TRUE.equals(s.getAttribute("isAdmin"));
  }
  public static void noCache(HttpServletResponse r) {
    r.setHeader("Cache-Control","no-store, no-cache, must-revalidate");
    r.setHeader("Pragma","no-cache");
  }
}
