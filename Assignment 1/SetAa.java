package src;

import java.sql.*;
import java.util.*;


public class SetAa {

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
			System.out.println("Enter how many Students : ");
			int n = sc.nextInt();
			
			pstmt = conn.prepareStatement("insert into student values(?,?,?)");
			
			for(int i=0 ; i<n ; i++)
			{
				System.out.println("Enter student roll number : ");
				int roll = sc.nextInt();
				
				sc.nextLine();
				
				System.out.println("Enter Student name : ");
				String name = sc.nextLine();
				
				System.out.println("Enter student marks : ");
				float marks = sc.nextFloat();
				
				pstmt.setInt(1,roll);
				pstmt.setString(2, name);
				pstmt.setFloat(3,marks);			
				pstmt.executeUpdate();		
				
				System.out.println("Done!!!!");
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
