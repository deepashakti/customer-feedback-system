package com.feedback;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
@WebServlet("/submit")
public class FeedbackServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException {
  req.setCharacterEncoding("UTF-8");
  String name=clean(req.getParameter("name")), email=clean(req.getParameter("email")), product=clean(req.getParameter("product")), msg=clean(req.getParameter("message"));
  int rating;
  try { rating=Integer.parseInt(req.getParameter("rating")); } catch(Exception e){ rating=0; }
  if(name.isBlank()||product.isBlank()||rating<1||rating>5||name.length()>100||product.length()>120||email.length()>160||msg.length()>3000) {
    res.sendRedirect("index.jsp?error=1"); return;
  }
  try(Connection c=DB.get(); PreparedStatement p=c.prepareStatement("INSERT INTO feedback(customer_name,email,product,rating,message) VALUES(?,?,?,?,?)")) {
    p.setString(1,name); p.setString(2,email.isBlank()?null:email); p.setString(3,product); p.setInt(4,rating); p.setString(5,msg); p.executeUpdate();
    res.sendRedirect("index.jsp?sent=1");
  } catch(Exception e){ throw new IOException("Could not save feedback. Please try again later.",e); }
 }
 private String clean(String s){return s==null?"":s.trim();}
}
