package com.feedback;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
@WebServlet("/admin/delete")
public class DeleteServlet extends HttpServlet {
 protected void doPost(HttpServletRequest q,HttpServletResponse r)throws IOException {
  if(!Security.admin(q)){r.sendError(401);return;}
  try(Connection c=DB.get();PreparedStatement p=c.prepareStatement("DELETE FROM feedback WHERE id=?")){
   p.setLong(1,Long.parseLong(q.getParameter("id")));p.executeUpdate();r.sendRedirect("dashboard.jsp");
  }catch(Exception e){throw new IOException(e);}
 }
}
