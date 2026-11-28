
import java.sql.*;

public class BankAccount
{
    public static void main(String[] args)
    {
        String url = "jdbc:mysql://localhost:3306/bank";
        String username = "root";
        String password = "sree";

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected");

            
            String query = "insert into bank_accounts values (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setString(2, "raji");
            ps.setString(3, "savings");
            ps.setDouble(4, 10000);

            ps.executeUpdate();

            System.out.println("Account created successfully");

            
            String query2 = "select * from bank_accounts";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query2);

            while(rs.next())
            {
                System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3) + " " +
                rs.getDouble(4));
            }

            int id = 101;

            String query3 = "select * from bank_accounts where account_id = ?";

            PreparedStatement ps2 = con.prepareStatement(query3);

            ps2.setInt(1, id);

            ResultSet rs2 = ps2.executeQuery();

            if(rs2.next())
            {
                System.out.println("Customer: " + rs2.getString(2));
                System.out.println("Balance: " + rs2.getDouble(4));
            }
            else
            {
                System.out.println("Account not found");
            }

            
            double deposit = 5000;

            String query4 = "update bank_accounts set balance = balance + ? where account_id = ?";

            PreparedStatement ps3 = con.prepareStatement(query4);

            ps3.setDouble(1, deposit);
            ps3.setInt(2, id);

            int result = ps3.executeUpdate();

            if(result > 0)
            {
                System.out.println("Amount deposited successfully");
            }
            else
            {
                System.out.println("Account not found");
            }

            
            double withdraw = 3000;

            String query5 = "select balance from bank_accounts where account_id = ?";

            PreparedStatement ps4 = con.prepareStatement(query5);

            ps4.setInt(1, id);

            ResultSet rs3 = ps4.executeQuery();

            if(rs3.next())
            {
                double balance = rs3.getDouble(1);

                if(withdraw <= balance)
                {
                    String query6 = "update bank_accounts set balance = balance - ? where account_id = ?";

                    PreparedStatement ps5 = con.prepareStatement(query6);

                    ps5.setDouble(1, withdraw);
                    ps5.setInt(2, id);

                    ps5.executeUpdate();

                    System.out.println("Amount withdrawn successfully");
                }
                else
                {
                    System.out.println("Insufficient balance");
                }
            }
            else
            {
                System.out.println("Account not found");
            }

            
            String query7 = "select balance from bank_accounts where account_id = ?";

            PreparedStatement ps6 = con.prepareStatement(query7);

            ps6.setInt(1, id);

            ResultSet rs4 = ps6.executeQuery();

            if(rs4.next())
            {
                System.out.println("Updated balance: " + rs4.getDouble(1));
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
