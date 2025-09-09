package deepak;
import java.sql.*;

public class Select_example {
  public static void main(String[] args) throws SQLException {
    Connection conn = DBConn.getConn();
    Statement stmt = conn.createStatement();
    
    ResultSet rs = stmt.executeQuery("SELECT * from emp");
    
    System.out.println("ID\tName\t\tDepartment\tSalary");
    System.out.println(".......................................................");
    
    
    while(rs.next()) {
      String id = rs.getString("EID");
      String name = rs.getString("ENAME");
      String dept = rs.getString("EADDRESS");
      double salary = rs.getDouble("ESALARY");
      
      System.out.println(id+"\t"+name+"\t\t"+dept+"\t\t"+salary);
    }
    rs.close();
    stmt.close();
    conn.close();
  }
}