
import java.sql.*;
import java.util.Scanner;

public class UpdateCustomer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/customer_db",
                "root",
                "your_password"
            );

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            String search = "select * from customers where customer_id = ?";

            PreparedStatement ps1 = con.prepareStatement(search);

            ps1.setInt(1, id);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                System.out.println("Customer Details:");
                System.out.println("Customer ID: " + rs.getInt("customer_id"));
                System.out.println("Customer Name: " + rs.getString("customer_name"));
                System.out.println("Existing Email: " + rs.getString("email"));
                System.out.println("Existing Phone: " + rs.getString("phone"));

                sc.nextLine();

                System.out.print("Enter New Email: ");
                String email = sc.nextLine();

                System.out.print("Enter New Phone: ");
                String phone = sc.nextLine();

                String update = "update customers set email = ?, phone = ? where customer_id = ?";

                PreparedStatement ps2 = con.prepareStatement(update);

                ps2.setString(1, email);
                ps2.setString(2, phone);
                ps2.setInt(3, id);

                int rows = ps2.executeUpdate();

                if (rows > 0) {
                    System.out.println("Customer details updated successfully.");
                } else {
                    System.out.println("No changes made.");
                }

                ps2.close();

                String query = "select * from customers where customer_id = ?";

                PreparedStatement ps3 = con.prepareStatement(query);

                ps3.setInt(1, id);

                ResultSet rs2 = ps3.executeQuery();

                if (rs2.next()) {
                    System.out.println("\nUpdated Customer Details:");
                    System.out.println("Customer ID: " + rs2.getInt("customer_id"));
                    System.out.println("Customer Name: " + rs2.getString("customer_name"));
                    System.out.println("New Email: " + rs2.getString("email"));
                    System.out.println("New Phone: " + rs2.getString("phone"));
                }

                rs2.close();
                ps3.close();

            } else {
                System.out.println("Customer not found.");
            }

            rs.close();
            ps1.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
