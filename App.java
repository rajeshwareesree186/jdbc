import java.sql.*;

class App {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "sree";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected !!!!!");

            String query = "INSERT INTO students VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 107);
            ps.setString(2, "Raji");
            ps.setInt(3, 20);
            ps.setString(4, "CSD");
            ps.setString(5, "Tirupati");

            int result = ps.executeUpdate();

            System.out.println(result + " Record Inserted Successfully!");

            ps.close();
            con.close();

        }
        catch (Exception e) {
            System.out.println("Error !");
        }
    }
}