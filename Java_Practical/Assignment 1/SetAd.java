package src;

import java.sql.*;
import java.util.Scanner;

public class SetAd
{
    public static void main(String args[])
    {
        Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		Scanner sc = new Scanner(System.in);
		
		try {
	        Class.forName("org.postgresql.Driver");
			System.out.println("Driver loded successfully!!!");
			
			conn = DriverManager.getConnection("jdbc:postgresql://localhost/atharva","postgres","");
			System.out.println("Connection created!!!");
	
	        int choice;
	
	        do
	        {
	            System.out.println("\n1. Insert Student");
	            System.out.println("2. Update Percentage");
	            System.out.println("3. Delete Student");
	            System.out.println("4. Exit");
	
	            System.out.print("Enter choice: ");
	            choice = sc.nextInt();
	
	            if(choice == 1)
	            {
	                System.out.print("Enter RollNo: ");
	                int roll = sc.nextInt();
	
	                System.out.print("Enter Name: ");
	                String name = sc.next();
	
	                System.out.print("Enter Percentage: ");
	                float per = sc.nextFloat();
	
	                PreparedStatement ps = conn.prepareStatement(
	                    "INSERT INTO STUDENT VALUES(?,?,?)"
	                );
	
	                ps.setInt(1, roll);
	                ps.setString(2, name);
	                ps.setFloat(3, per);
	
	                ps.executeUpdate();
	
	                System.out.println("Record Inserted");
	            }
	
	            else if(choice == 2)
	            {
	                System.out.print("Enter RollNo: ");
	                int roll = sc.nextInt();
	
	                System.out.print("Enter New Percentage: ");
	                float per = sc.nextFloat();
	
	                PreparedStatement ps = conn.prepareStatement(
	                    "UPDATE STUDENT SET percentage=? WHERE roll_no=?"
	                );
	
	                ps.setFloat(1, per);
	                ps.setInt(2, roll);
	
	                ps.executeUpdate();
	
	                System.out.println("Record Updated");
	            }
	
	            else if(choice == 3)
	            {
	                System.out.print("Enter RollNo: ");
	                int roll = sc.nextInt();
	
	                PreparedStatement ps = conn.prepareStatement(
	                    "DELETE FROM STUDENT WHERE rollno=?"
	                );
	
	                ps.setInt(1, roll);
	
	                ps.executeUpdate();
	
	                System.out.println("Record Deleted");
	            }
	
	        } while(choice != 4);
	
	        conn.close();
	        sc.close();
		}
		catch(Exception e) {
			System.out.println("Error: " + e);
		}
    }
}