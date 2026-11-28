import java. sql.*;
public class Jdbc2
{
    public static void main(String[] args) {
        String url= "jdbc:mysql://localhost:3306/college";
        String password = "sree";
        String username = "root";

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url,username,password);

            System.out.println("Database connected");

            String query = "Insert into employees values (?,?,?,?,?)";

            PreparedStatement  ps = con.prepareStatement(query);

            ps.setInt(1,101);
            ps.setString(2,"raji");
            ps.setString(3,"chittoor");
            ps.setDouble(4,100000.0);
            ps.setString(5,"csd");

            int result = ps.executeUpdate();
            System.out.println("Recoed inserted successfully");

            String query1 = "select * from employees";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query1);
            while(rs.next())
            {
                System.out.println("rs.getInt(1)");
                System.out.println("rs.getString(2)");
                System.out.println("rs.getString(3)");
                System.out.println("rs.getDouble(4)");
                System.out.println("rs.getString(5)");
            }

            String query2 = "select * from employees where employee_id = ?";

            PreparedStatement ps2 = con.prepareStatement(query2);

            ps2.setInt(1, 101);

            ResultSet rs2 = ps2.executeQuery();


            if(rs2.next())
{
    System.out.println(rs2.getString("employee_name"));
    System.out.println(rs2.getString("designation"));
    System.out.println(rs2.getDouble("salary"));
}
else
{
    System.out.println("Employee ID does not exist");
}



        }
        catch( Exception e)
        {
            System.out.println("Error !");
        }
    }
}