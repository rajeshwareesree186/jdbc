
import java.sql.*;

public class Product
{
    public static void main(String[] args)
    {
        String url = "jdbc:mysql://localhost:3306/retail";
        String username = "root";
        String password = "sre";

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected");

            // insert product
            String query = "insert into products values (?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setString(2, "laptop");
            ps.setString(3, "electronics");
            ps.setDouble(4, 50000);
            ps.setInt(5, 5);

            ps.executeUpdate();

            System.out.println("Product inserted");

            
            String query2 = "select * from products";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query2);

            while(rs.next())
            {
                System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3) + " " +
                rs.getDouble(4) + " " +
                rs.getInt(5));
            }

            
            String query3 = "select * from products where product_id = ?";

            PreparedStatement ps2 = con.prepareStatement(query3);

            ps2.setInt(1, 101);

            ResultSet rs2 = ps2.executeQuery();

            if(rs2.next())
            {
                System.out.println(rs2.getString(2));
                System.out.println(rs2.getString(3));
                System.out.println(rs2.getDouble(4));
            }
            else
            {
                System.out.println("Product not found");
            }

            
            String query4 = "select * from products where category = ?";

            PreparedStatement ps3 = con.prepareStatement(query4);

            ps3.setString(1, "electronics");

            ResultSet rs3 = ps3.executeQuery();

            while(rs3.next())
            {
                System.out.println(rs3.getString(2));
            }

            
            String query5 = "select * from products where stock_quantity < 10";

            Statement st2 = con.createStatement();

            ResultSet rs4 = st2.executeQuery(query5);

            while(rs4.next())
            {
                System.out.println(rs4.getString(2));
            }

            
            String query6 = "select count(*) from products";

            Statement st3 = con.createStatement();

            ResultSet rs5 = st3.executeQuery(query6);

            if(rs5.next())
            {
                System.out.println("Total products: " + rs5.getInt(1));
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
