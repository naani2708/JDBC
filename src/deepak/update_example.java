package deepak;
import java.sql.*;
import java.util.*;
public class update_example {
 public static void main(String[] args) throws Exception{
 Connection con = DBConn.getConn();
 Statement stmt = con.createStatement();
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the empid to Update");
 String EID = sc.nextLine();
 System.out.println("Enter the new salary");
 double newSalary = sc.nextDouble();
 int rowsAffected = stmt.executeUpdate(
         "UPDATE emp SET ESALARY = " + newSalary + " WHERE EID = " + EID
     );
 if(rowsAffected>0) {
  System.out.println("Record updated sucess");
 }else {
  System.out.println("Employee ID not found. Update failed");
 }
 stmt.close();
 con.close();
 sc.close();
 }
}