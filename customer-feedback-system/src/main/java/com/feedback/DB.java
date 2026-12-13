package com.feedback;
import java.sql.*;
public class DB {
  public static Connection get() throws SQLException {
    String url=System.getenv("DATABASE_URL");
    String user=System.getenv("DB_USER"), pass=System.getenv("DB_PASSWORD");
    if(url==null || url.isBlank()) {
      url="jdbc:mysql://localhost:3306/customer_feedback?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
      user=(user==null?"root":user); pass=(pass==null?"":pass);
    }
    return DriverManager.getConnection(url,user==null?"":user,pass==null?"":pass);
  }
  public static void init() throws SQLException {
    try(Connection c=get(); Statement s=c.createStatement()) {
      s.executeUpdate("CREATE TABLE IF NOT EXISTS admins (id INT PRIMARY KEY AUTO_INCREMENT, username VARCHAR(80) UNIQUE NOT NULL, password_hash VARCHAR(100) NOT NULL, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
      s.executeUpdate("CREATE TABLE IF NOT EXISTS feedback (id BIGINT PRIMARY KEY AUTO_INCREMENT, customer_name VARCHAR(100) NOT NULL, email VARCHAR(160), product VARCHAR(120) NOT NULL, rating INT NOT NULL, message TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, INDEX(created_at))");
    }
  }
}
