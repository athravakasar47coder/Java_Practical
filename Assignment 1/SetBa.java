package src;

import java.sql.*;
import java.util.Scanner;

public class SetBa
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


	        do {
	            System.out.println("\n1. Insert");
	            System.out.println("2. Modify");
	            System.out.println("3. Delete");
	            System.out.println("4. Search");
	            System.out.println("5. View All");
	            System.out.println("6. Exit");
	
	            System.out.print("Enter Choice: ");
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
		                    "insert into Student values(?,?,?)"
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
		                    "update Student set percentage=? where roll_no=?"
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
		                    "delete from student where rollno=?"
		                );
		
		                ps.setInt(1, roll);
		
		                ps.executeUpdate();
		
		                System.out.println("Record Deleted");
		            }
		            
		            else if(choice == 4)
		            {
		            	stmt = conn.createStatement();
		                System.out.print("Enter RollNo: ");
		                int roll = sc.nextInt();
		
		                PreparedStatement ps = conn.prepareStatement(
		                    "select * from Student where roll_no=?"
		                );
		                ps.setInt(1, roll);
		                
		                rs = ps.executeQuery();
		                if(rs.next())
		    			{
		                	System.out.println("Student roll no : " + rs.getInt("roll_no"));
							System.out.println("Student name : " + rs.getString("sname"));
							System.out.println("Student percentage : " + rs.getString("percentage"));
		    			}
						
		            }
		            
		            else if(choice == 5) {
		            	stmt = conn.createStatement();
		    			rs = stmt.executeQuery("select * from student");
		    			
		    			while(rs.next())
		    			{
		    				int rn = rs.getInt("roll_no");
		    				String name = rs.getString("sname");
		    				float per = rs.getFloat("percentage");
		    				
		    				System.out.println(rn + "\t" + name + "\t" + per);
		    			}
		            }
		            else {
		            	System.out.println("Invalid Input command");
		            }
		        } while(choice != 6);
		
		        conn.close();
		sc.close();
		}
			
		catch(Exception e) {
			System.out.println("Error: " + e);
		}
    }
}

