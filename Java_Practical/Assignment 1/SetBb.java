package src;

import java.sql.*;
import java.util.*;

public class SetBb
{
    public static void main(String args[])
    {
        Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
        PreparedStatement ps;
		Scanner sc = new Scanner(System.in);
		
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loded successfully!!!");
			
			conn = DriverManager.getConnection("jdbc:postgresql://localhost/atharva","postgres","");
			System.out.println("Connection created!!!");
	
	        int choice;

	        do {
	            System.out.println("\n1.Insert");
	            System.out.println("2.Modify");
	            System.out.println("3.Delete");
	            System.out.println("4.Search");
	            System.out.println("5.View All");
	            System.out.println("6.Exit");
	
	            System.out.print("Enter choice: ");
	            choice = sc.nextInt();
	
	
	            switch(choice) {
	
	                case 1:
	                    ps = conn.prepareStatement(
	                    "insert into mobile values(?,?,?,?,?,?,?,?,?)");
	
	                    System.out.print("Model Number: ");
	                    ps.setInt(1, sc.nextInt());
	
	                    System.out.print("Model Name: ");
	                    ps.setString(2, sc.next());
	
	                    System.out.print("Model Color: ");
	                    ps.setString(3, sc.next());
	
	                    System.out.print("Sim Type: ");
	                    ps.setString(4, sc.next());
	
	                    System.out.print("Network Type: ");
	                    ps.setString(5, sc.next());
	
	                    System.out.print("Battery Capacity: ");
	                    ps.setInt(6, sc.nextInt());
	
	                    System.out.print("Internal Storage: ");
	                    ps.setInt(7, sc.nextInt());
	
	                    System.out.print("RAM: ");
	                    ps.setInt(8, sc.nextInt());
	
	                    System.out.print("Processor Type: ");
	                    ps.setString(9, sc.next());
	
	                    ps.executeUpdate();
	                    System.out.println("Record Inserted");
	                    break;
	
	                case 2:
	                    ps = conn.prepareStatement(
	                    "update mobile set model_name=?, model_color=?, sim_type=?, networktype=?, batterycapacity=?, internalstorage=?, ram=?, processortype=? where model_number=?");
	
	                    System.out.print("Enter Model Number: ");
	                    int id = sc.nextInt();
	
	                    System.out.print("Model Name: ");
	                    ps.setString(1, sc.next());
	
	                    System.out.print("Model Color: ");
	                    ps.setString(2, sc.next());
	
	                    System.out.print("Sim Type: ");
	                    ps.setString(3, sc.next());
	
	                    System.out.print("Network Type: ");
	                    ps.setString(4, sc.next());
	
	                    System.out.print("Battery Capacity: ");
	                    ps.setInt(5, sc.nextInt());
	
	                    System.out.print("Internal Storage: ");
	                    ps.setInt(6, sc.nextInt());
	
	                    System.out.print("RAM: ");
	                    ps.setInt(7, sc.nextInt());
	
	                    System.out.print("Processor Type: ");
	                    ps.setString(8, sc.next());
	
	                    ps.setInt(9, id);
	
	                    int a = ps.executeUpdate();
	                    System.out.println(a > 0 ? "Record Updated" : "Record Not Found");
	                    break;
	
	                case 3:
	                    ps = conn.prepareStatement(
	                    "delete from mobile where model_number=?");
	
	                    System.out.print("Enter Model Number: ");
	                    ps.setInt(1, sc.nextInt());
	
	                    int b = ps.executeUpdate();
	                    System.out.println(b > 0 ? "Record Deleted" : "Record Not Found");
	                    break;
	
	                case 4:
	                    ps = conn.prepareStatement(
	                    "select * from mobile where model_number=?");
	
	                    System.out.print("Enter Model Number: ");
	                    ps.setInt(1, sc.nextInt());
	
	                    rs = ps.executeQuery();
	
	                    while(rs.next()) {
	                        System.out.println(
	                        rs.getInt(1) + " " +
	                        rs.getString(2) + " " +
	                        rs.getString(3) + " " +
	                        rs.getString(4) + " " +
	                        rs.getString(5) + " " +
	                        rs.getInt(6) + " " +
	                        rs.getInt(7) + " " +
	                        rs.getInt(8) + " " +
	                        rs.getString(9));
	                    }
	                    break;
	
	                case 5:
	                    ps = conn.prepareStatement("select * from mobile");
	                    rs = ps.executeQuery();
	
	                    while(rs.next()) {
	                        System.out.println(
	                        rs.getInt(1) + " " +
	                        rs.getString(2) + " " +
	                        rs.getString(3) + " " +
	                        rs.getString(4) + " " +
	                        rs.getString(5) + " " +
	                        rs.getInt(6) + " " +
	                        rs.getInt(7) + " " +
	                        rs.getInt(8) + " " +
	                        rs.getString(9));
	                    }
	                    break;
	
	                case 6:
	                    System.out.println("Exit");
	                    break;
	
	                default:
	                    System.out.println("Invalid Choice");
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