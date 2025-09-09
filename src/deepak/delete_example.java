package deepak;

import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class delete_example {
  public static void main(String[] args) throws Exception {
        Connection con = DBConn.getConn();
        Statement stmt = con.createStatement();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the empid to Delete:");
        String EID = sc.nextLine();

        int rowsAffected = stmt.executeUpdate(
            "DELETE FROM emp WHERE EID = " + EID
        ); 

        if (rowsAffected > 0) {
            System.out.println("Record deleted successfully.");
        } else {
            System.out.println("Employee ID not found. Deletion failed.");
        }

        stmt.close();
        con.close();
        sc.close();
    }
}