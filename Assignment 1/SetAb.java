package src;
import java.sql.*;
import java.util.Scanner;

public class SetAb {

	public static void main(String[] args) {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		Scanner sc = new Scanner(System.in);
		PreparedStatement pstmt = null;
		
		try
		{
			
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loded successfully!!!");
	
			conn = DriverManager.getConnection("jdbc:postgresql://localhost/atharva","postgres","");
			System.out.println("Connection created!!!");

			stmt = conn.createStatement();
			
			System.out.println("Enter Employee id : ");
			int id = sc.nextInt();
			
			pstmt = conn.prepareStatement("select * from Employee where empid = (?)");
			pstmt.setInt(1,id);
			
			rs = pstmt.executeQuery();
			
			if(rs.next())
			{
				System.out.println("Employee id : " + rs.getInt("empid"));
				System.out.println("Employee name : " + rs.getString("empname"));
				System.out.println("Employee salary : " + rs.getString("salary"));
				System.out.println("Employee department : " + rs.getString("dept"));
			}
			
			stmt.close();
			conn.close();
		}
		catch(Exception e)
		{
			System.out.println("Error : " + e);
		}
	}
}