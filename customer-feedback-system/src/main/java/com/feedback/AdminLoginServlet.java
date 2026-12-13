package com.feedback;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;
@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws IOException {
  String u=q.getParameter("username"), p=q.getParameter("password");
  try(Connection c=DB.get();PreparedStatement s=c.prepareStatement("SELECT password_hash FROM admins WHERE username=?")){
   s.setString(1,u);try(ResultSet x=s.executeQuery()){
    if(x.next()&&p!=null&&BCrypt.checkpw(p,x.getString(1))){
     HttpSession old=q.getSession(false);if(old!=null)old.invalidate();
     HttpSession session=q.getSession(true);session.setAttribute("isAdmin",true);session.setAttribute("adminUser",u);session.setMaxInactiveInterval(1800);
     r.sendRedirect("dashboard.jsp");return;
    }
   }
  }catch(Exception e){throw new IOException(e);}
  r.sendRedirect("login.jsp?error=1");
 }
}
