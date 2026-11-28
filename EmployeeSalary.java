
import java.sql.*;

public class EmployeeSalary
{
    public static void main(String[] args)
    {
        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "sr";

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected");

            
            String query = "insert into employees values (?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setString(2, "name1");
            ps.setString(3, "developer");
            ps.setDouble(4, 30000);
            ps.setString(5, "cse");
            ps.executeUpdate();

            ps.setInt(1, 102);
            ps.setString(2, "name2");
            ps.setString(3, "tester");
            ps.setDouble(4, 25000);
            ps.setString(5, "ece");
            ps.executeUpdate();

            ps.setInt(1, 103);
            ps.setString(2, "name3");
            ps.setString(3, "manager");
            ps.setDouble(4, 50000);
            ps.setString(5, "hr");
            ps.executeUpdate();

            ps.setInt(1, 104);
            ps.setString(2, "name4");
            ps.setString(3, "analyst");
            ps.setDouble(4, 40000);
            ps.setString(5, "cse");
            ps.executeUpdate();

            ps.setInt(1, 105);
            ps.setString(2, "name5");
            ps.setString(3, "designer");
            ps.setDouble(4, 35000);
            ps.setString(5, "it");
            ps.executeUpdate();

            System.out.println("Employees inserted");


            String query2 = "select * from employees";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query2);

            while(rs.next())
            {
                System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3) + " " +
                rs.getDouble(4) + " " +
                rs.getString(5));
            }

            
            int id = 101;
            double salary = 60000;

            String query3 = "update employees set salary = ? where employee_id = ?";

            PreparedStatement ps2 = con.prepareStatement(query3);

            ps2.setDouble(1, salary);
            ps2.setInt(2, id);

            int result = ps2.executeUpdate();

            if(result > 0)
            {
                System.out.println("Salary updated successfully");
            }
            else
            {
                System.out.println("Employee ID does not exist");
            }

            // display updated employee
            String query4 = "select * from employees where employee_id = ?";

            PreparedStatement ps3 = con.prepareStatement(query4);

            ps3.setInt(1, id);

            ResultSet rs2 = ps3.executeQuery();

            if(rs2.next())
            {
                System.out.println(rs2.getInt(1) + " " +
                rs2.getString(2) + " " +
                rs2.getString(3) + " " +
                rs2.getDouble(4) + " " +
                rs2.getString(5));
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
