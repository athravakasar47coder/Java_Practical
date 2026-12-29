package javaPractice;
import java.sql.*;
import java.util.Scanner;
public class setbq3 {

	public static void main(String[] args) 
	{
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs= null;
		Scanner sc =new Scanner(System.in);
		
		try
		{
			Class.forName("org.postgresql.Driver");
			
			conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres","postgres","");
			
			System.out.println("Connection created successfully!!!");
			
			stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			
			rs = stmt.executeQuery("select * from employee");
			
			int ch;
			
			do
			{
				System.out.println("\n1.Move Forward");
				System.out.println("2.Move Backward");
				System.out.println("3.First Row");
				System.out.println("4.Last row");
				System.out.println("5.Specific row");
				System.out.println("6.exit");
				
				System.out.println("Enter Choice: ");
				ch = sc.nextInt();
				
				switch(ch)
				{
				case 1 : 
					if(rs.next())
							display(rs);
					else
						System.out.println("No next record");
					break;
					
				case 2 : 
					if(rs.previous())
						display(rs);
					else
						System.out.println("No previous records");
					break;
					
				case 3 : 
					if(rs.first())
						display(rs);
					else
						System.out.println("Table is empty");
					break;
					
				case 4 : 
					if(rs.last())
						display(rs);
					else
						System.out.println("Table is empty");
					break;
					
				case 5 : 
					System.out.println("Enter row number : ");
					int row = sc.nextInt();
					
					if(rs.absolute(row))
						display(rs);
					else
						System.out.println("Invalid row number!!!");
					
				case 6 :
					System.out.println("Program terminated!!!");
					break;
					
				default:
					System.out.println("Invalid choice!!!");
				}
				
			}while(ch!=6);
			
			rs.close();
			stmt.close();
			conn.close();
		}
		catch(Exception e)
		{
			System.out.println("Error : " + e);
		}
		
		sc.close();
		
	}
	
	//method/function to display current row
	static void display(ResultSet rs) throws SQLException
	{
		System.out.println("\nEmployee id : " + rs.getInt("empid"));
		System.out.println("Employee name : " + rs.getString("empname"));
		System.out.println("Salary : " + rs.getInt("salary"));
		System.out.println("Department : " + rs.getString("dept"));
	}

}
