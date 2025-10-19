package config;
import java.io.FileInputStream; import java.io.IOException;
import java.sql.*; import java.util.Properties;
public class DatabaseConnection {
  private static Properties loadProps(){
    Properties p=new Properties();
    try(FileInputStream fis=new FileInputStream("db.properties")){ p.load(fis); }
    catch(IOException e){ throw new RuntimeException("db.properties no encontrado", e); }
    return p;
  }
  public static Connection getConnection() throws SQLException {
    Properties p=loadProps();
    return DriverManager.getConnection(p.getProperty("db.url"), p.getProperty("db.user"), p.getProperty("db.password"));
  }
}
