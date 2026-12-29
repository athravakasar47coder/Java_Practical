package src;


import java.sql.*;

class Demo{
	public static void main(String[] args){
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try{
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loaded Successfully");
			con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/atharva", "postgres", "");
			System.out.println("connection created Successfully");
			
			stmt = con.createStatement();
			int ans = stmt.executeUpdate("insert into student values(36, 'karan', 56.66)");
			System.out.println("Record Inserted !!!");
			
			stmt.close();
			con.close();
		}
		catch(Exception e){
			System.out.println("Error: " + e);
		}
	}
}