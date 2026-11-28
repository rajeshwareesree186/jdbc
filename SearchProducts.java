
import java.sql.*;
import java.util.Scanner;

public class SearchProducts {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shop",
                "root",
                "your_password"
            );

            System.out.print("Enter minimum price: ");
            double min = sc.nextDouble();

            System.out.print("Enter maximum price: ");
            double max = sc.nextDouble();

            String query = "select * from products where price between ? and ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, min);
            ps.setDouble(2, max);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("Products within your budget:");

            while (rs.next()) {
                found = true;

                System.out.println(
                    "Product Name: " + rs.getString("product_name") +
                    " Price: " + rs.getDouble("price")
                );
            }

            if (!found) {
                System.out.println("No products available in this price range.");
            }

            rs.close();
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
