
import java.sql.*;

public class StudentMarks
{
    public static void main(String[] args)
    {
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "sr";

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected");

            
            String query = "insert into student_marks values (?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setInt(2, 1);
            ps.setString(3, "java");
            ps.setInt(4, 90);
            ps.setString(5, "pass");

            ps.executeUpdate();

            System.out.println("Marks inserted successfully");

            
            String query2 = "select * from student_marks";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query2);

            while(rs.next())
            {
                System.out.println(rs.getInt(1) + " " +
                rs.getInt(2) + " " +
                rs.getString(3) + " " +
                rs.getInt(4) + " " +
                rs.getString(5));
            }

            
            String query3 = "select * from student_marks where student_id = ?";

            PreparedStatement ps2 = con.prepareStatement(query3);

            ps2.setInt(1, 1);

            ResultSet rs2 = ps2.executeQuery();

            while(rs2.next())
            {
                System.out.println(rs2.getString(3) + " " + rs2.getInt(4));
            }

            
            String query4 = "select * from student_marks where marks > 80";

            Statement st2 = con.createStatement();

            ResultSet rs3 = st2.executeQuery(query4);

            while(rs3.next())
            {
                System.out.println(rs3.getInt(2) + " " + rs3.getInt(4));
            }

            
            String query5 = "select * from student_marks where marks < 35";

            Statement st3 = con.createStatement();

            ResultSet rs4 = st3.executeQuery(query5);

            while(rs4.next())
            {
                System.out.println(rs4.getInt(2) + " " + rs4.getInt(4));
            }

            
            String query6 = "update student_marks set marks = ? where student_id = ?";

            PreparedStatement ps3 = con.prepareStatement(query6);

            ps3.setInt(1, 95);
            ps3.setInt(2, 1);

            ps3.executeUpdate();

            System.out.println("Marks updated successfully");

            
            String query7 = "select max(marks) from student_marks";

            Statement st4 = con.createStatement();

            ResultSet rs5 = st4.executeQuery(query7);

            if(rs5.next())
            {
                System.out.println("Highest marks: " + rs5.getInt(1));
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
