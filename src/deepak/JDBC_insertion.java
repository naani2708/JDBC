package deepak;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;
 public class JDBC_insertion {
  public static void main(String[] args)throws Exception{
  Connection con=DBConn.getConn();
  Statement stmt=con.createStatement();
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter EID : ");
  int EID=sc.nextInt();
  sc.nextLine();
  System.out.println("Enter ENAME : ");
  String ENAME=sc.nextLine();
  System.out.println("Enter EADDRESS : ");
  String EADDRESS=sc.nextLine();
  System.out.println("Enter salary : ");
  double ESALARY =sc.nextDouble();
  int i=stmt.executeUpdate("INSERT INTO emp (EID,ENAME,EADDRESS,ESALARY) VALUES("+EID+ ",'"+ENAME+ "','"+EADDRESS+ "',"+ESALARY+ ")");
  if(i==1) {
   System.out.println("Record inserted successfully.");
  }else {
   System.out.println("Insertion failed");
  }
  stmt.close();
  con.close();
  sc.close();
 }
}