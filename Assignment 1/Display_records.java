package src;

// 

import java.sql.*;

public class Display_records {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try{
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loaded Successfully");
			
			con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/atharva", "postgres", "");
			System.out.println("connection created Successfully");
			
			stmt = con.createStatement();
			rs = stmt.executeQuery("select * from student;");
			while(rs.next()) {
				int rn = rs.getInt("roll_no");
				String name = rs.getString("sname");
				float marks = rs.getFloat("marks");

				System.out.println(rn + "\t" + name + "\t" + marks);
			}
			
			stmt.close();
			con.close();
		}
		catch(Exception e){
			System.out.println("Error: " + e);
		}
	}

}
