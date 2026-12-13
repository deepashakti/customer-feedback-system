package com.feedback;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
@WebListener
public class App implements ServletContextListener {
  public void contextInitialized(ServletContextEvent e) {
    try { DB.init(); } catch(Exception ex) { throw new RuntimeException("Database initialization failed. Check DATABASE_URL / DB_USER / DB_PASSWORD.",ex); }
  }
}
