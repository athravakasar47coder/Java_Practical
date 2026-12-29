package src;
import java.sql.*;

public class SetAc {

	public static void main(String[] args) {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try
		{
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loded successfully!!!");
			
			conn = DriverManager.getConnection("jdbc:postgresql://localhost/atharva","postgres","");
			System.out.println("Connection created!!!");
			
			stmt = conn.createStatement();
			rs = stmt.executeQuery("select * from student");
			
			while(rs.next())
			{
				int rn = rs.getInt("roll_no");
				String name = rs.getString("sname");
				float per = rs.getFloat("marks");
				
				System.out.println(rn + "\t" + name + "\t" + per);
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