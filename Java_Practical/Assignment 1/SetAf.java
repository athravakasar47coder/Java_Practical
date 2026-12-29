package src;

import java.sql.*;

public class SetAf {
    public static void main(String args[]) throws Exception
    {
        Class.forName("org.postgresql.Driver");

        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/atharva", "postgres", "");

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("select * from student");

        ResultSetMetaData md = rs.getMetaData();

        int n = md.getColumnCount();

        for(int i = 1; i <= n; i++)
        {
            System.out.println("Column Name: " + md.getColumnName(i));
            System.out.println("Data Type: " + md.getColumnTypeName(i));
            System.out.println("Table Name: " + md.getTableName(i));
            System.out.println();
        }

        con.close();
    }
}
