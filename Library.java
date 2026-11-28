
import java.sql.*;

public class Library
{
    public static void main(String[] args)
    {
        String url = "jdbc:mysql://localhost:3306/library";
        String username = "root";
        String password = "sree";

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected");

            
            String query = "insert into books values (?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setString(2, "java");
            ps.setString(3, "james");
            ps.setString(4, "programming");
            ps.setInt(5, 5);

            ps.executeUpdate();

            System.out.println("Book inserted successfully");

            String query2 = "select * from books";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query2);

            while(rs.next())
            {
                System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3) + " " +
                rs.getString(4) + " " +
                rs.getInt(5));
            }

            String query3 = "select * from books where book_id = ?";

            PreparedStatement ps2 = con.prepareStatement(query3);

            ps2.setInt(1, 101);

            ResultSet rs2 = ps2.executeQuery();

            if(rs2.next())
            {
                System.out.println(rs2.getString(2));
                System.out.println(rs2.getString(3));
                System.out.println(rs2.getString(4));
                System.out.println(rs2.getInt(5));
            }
            else
            {
                System.out.println("Book not found");
            }

            
            String query4 = "select * from books where author = ?";

            PreparedStatement ps3 = con.prepareStatement(query4);

            ps3.setString(1, "james");

            ResultSet rs3 = ps3.executeQuery();

            while(rs3.next())
            {
                System.out.println(rs3.getString(2));
            }

            
            String query5 = "select * from books where category = ?";

            PreparedStatement ps4 = con.prepareStatement(query5);

            ps4.setString(1, "programming");

            ResultSet rs4 = ps4.executeQuery();

            while(rs4.next())
            {
                System.out.println(rs4.getString(2));
            }

            
            String query6 = "update books set available_copies = ? where book_id = ?";

            PreparedStatement ps5 = con.prepareStatement(query6);

            ps5.setInt(1, 10);
            ps5.setInt(2, 101);

            int result = ps5.executeUpdate();

            if(result > 0)
            {
                System.out.println("Copies updated successfully");
            }
            else
            {
                System.out.println("Book not found");
            }

            
            String query7 = "select * from books where available_copies = 0";

            Statement st2 = con.createStatement();

            ResultSet rs5 = st2.executeQuery(query7);

            while(rs5.next())
            {
                System.out.println(rs5.getString(2));
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
