package com.feedback;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;
@WebServlet("/admin/setup")
public class AdminSetupServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse r)throws IOException {
  Security.noCache(r);
  try(Connection c=DB.get(); Statement s=c.createStatement(); ResultSet x=s.executeQuery("SELECT COUNT(*) FROM admins")) {
   x.next(); if(x.getInt(1)>0){r.sendError(404);return;}
  } catch(Exception e){throw new IOException(e);}
  r.setContentType("text/html;charset=UTF-8");
  r.getWriter().println("<!doctype html><html><head><meta name='viewport' content='width=device-width,initial-scale=1'><link rel='stylesheet' href='../style.css'><title>Initial admin setup</title></head><body><main class='card'><h1>Initial admin setup</h1><p>Create the first administrator. Use the one-time setup key configured in your hosting environment.</p><form method='post'><label>Setup key<input name='setupKey' type='password' required></label><label>Admin username<input name='username' value='admin' maxlength='80' required></label><label>New password<input name='password' type='password' minlength='12' required></label><button>Create admin</button></form></main></body></html>");
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws IOException {
  String expected=System.getenv("ADMIN_SETUP_KEY"), supplied=q.getParameter("setupKey"), user=q.getParameter("username"), pass=q.getParameter("password");
  if(expected==null||expected.length()<24||supplied==null||!java.security.MessageDigest.isEqual(expected.getBytes(),supplied.getBytes())){r.sendError(403,"Invalid setup key");return;}
  if(user==null||!user.matches("[A-Za-z0-9_.-]{3,80}")||pass==null||pass.length()<12){r.sendError(400,"Use a valid username and a password of at least 12 characters.");return;}
  try(Connection c=DB.get(); Statement s=c.createStatement(); ResultSet x=s.executeQuery("SELECT COUNT(*) FROM admins")){
   x.next(); if(x.getInt(1)>0){r.sendError(409,"Admin already exists. Setup is closed.");return;}
   try(PreparedStatement p=c.prepareStatement("INSERT INTO admins(username,password_hash) VALUES(?,?)")){
    p.setString(1,user);p.setString(2,BCrypt.hashpw(pass,BCrypt.gensalt(12)));p.executeUpdate();
   }
   r.sendRedirect("../admin/login.jsp?created=1");
  }catch(Exception e){throw new IOException(e);}
 }
}
