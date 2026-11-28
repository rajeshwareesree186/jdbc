
import java.sql.*;

public class Customer
{
    public static void main(String[] args)
    {
        String url = "jdbc:mysql://localhost:3306/shopping";
        String username = "root";
        String password = "sr";

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected");

            
            String query = "insert into customers values (?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setString(2, "raji");
            ps.setString(3, "raji@gmail.com");
            ps.setString(4, "987688888");
            ps.setString(5, "chittoor");

            ps.executeUpdate();

            System.out.println("Customer registered");

            
            String query2 = "select * from customers";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query2);

            while(rs.next())
            {
                System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3) + " " +
                rs.getString(4) + " " +
                rs.getString(5));
            }

            
            String query3 = "select * from customers where customer_id = ?";

            PreparedStatement ps2 = con.prepareStatement(query3);

            ps2.setInt(1, 101);

            ResultSet rs2 = ps2.executeQuery();

            if(rs2.next())
            {
                System.out.println(rs2.getString(2));
                System.out.println(rs2.getString(3));
                System.out.println(rs2.getString(4));
                System.out.println(rs2.getString(5));
            }
            else
            {
                System.out.println("Customer not found");
            }

            
            String query4 = "select * from customers where phone = ?";

            PreparedStatement ps3 = con.prepareStatement(query4);

            ps3.setString(1, "9876543210");

            ResultSet rs3 = ps3.executeQuery();

            if(rs3.next())
            {
                System.out.println(rs3.getString(2));
                System.out.println(rs3.getString(4));
            }
            else
            {
                System.out.println("Customer not found");
            }

           
            String query5 = "select * from customers where city = ?";

            PreparedStatement ps4 = con.prepareStatement(query5);

            ps4.setString(1, "chittoor");

            ResultSet rs4 = ps4.executeQuery();

            if(rs4.next())
            {
                do
                {
                    System.out.println(rs4.getString(2));
                }
                while(rs4.next());
            }
            else
            {
                System.out.println("Customer not found");
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
