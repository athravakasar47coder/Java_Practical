package src;

import java.sql.*;

class SetAe
{
    public static void main(String args[]) throws Exception
    {
        Class.forName("org.postgresql.Driver");

        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/atharva", "postgres", "");

        DatabaseMetaData db = con.getMetaData();

        System.out.println("Database Name: " + db.getDatabaseProductName());
        System.out.println("Driver Name: " + db.getDriverName());

        ResultSet rs = db.getTables(null, "public", "%", new String[]{"TABLE"});

        System.out.println("Tables in Database:");

        while(rs.next())
        {
            System.out.println(rs.getString("TABLE_NAME"));
        }

        con.close();
    }
}