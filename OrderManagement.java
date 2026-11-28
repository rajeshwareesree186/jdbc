
import java.sql.*;
import java.util.Scanner;

public class OrderManagement {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shopping",
            "root",
            "your_password"
        );

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. insert order");
            System.out.println("2. display all orders");
            System.out.println("3. search order by id");
            System.out.println("4. search by customer");
            System.out.println("5. update order status");
            System.out.println("6. display pending orders");
            System.out.println("7. delete cancelled order");
            System.out.println("8. exit");

            System.out.println("enter choice:");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("enter order id:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("enter customer name:");
                String name = sc.nextLine();

                System.out.println("enter product name:");
                String product = sc.nextLine();

                System.out.println("enter quantity:");
                int quantity = sc.nextInt();

                System.out.println("enter total amount:");
                double amount = sc.nextDouble();
                sc.nextLine();

                System.out.println("enter order status:");
                String status = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "insert into orders values(?,?,?,?,?,?)"
                );

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, product);
                ps.setInt(4, quantity);
                ps.setDouble(5, amount);
                ps.setString(6, status);

                ps.executeUpdate();
                System.out.println("order inserted successfully");
            }

            else if (choice == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("select * from orders");

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("order_id") + " " +
                        rs.getString("customer_name") + " " +
                        rs.getString("product_name") + " " +
                        rs.getInt("quantity") + " " +
                        rs.getDouble("total_amount") + " " +
                        rs.getString("order_status")
                    );
                }
            }

            else if (choice == 3) {
                System.out.println("enter order id:");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "select * from orders where order_id=?"
                );

                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("order_id") + " " +
                        rs.getString("customer_name") + " " +
                        rs.getString("product_name") + " " +
                        rs.getInt("quantity") + " " +
                        rs.getDouble("total_amount") + " " +
                        rs.getString("order_status")
                    );
                }
            }

            else if (choice == 4) {
                System.out.println("enter customer name:");
                String name = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "select * from orders where customer_name=?"
                );

                ps.setString(1, name);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("order_id") + " " +
                        rs.getString("product_name") + " " +
                        rs.getInt("quantity") + " " +
                        rs.getDouble("total_amount") + " " +
                        rs.getString("order_status")
                    );
                }
            }

            else if (choice == 5) {
                System.out.println("enter order id:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("enter new status:");
                String status = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "update orders set order_status=? where order_id=?"
                );

                ps.setString(1, status);
                ps.setInt(2, id);

                ps.executeUpdate();
                System.out.println("order status updated");
            }

            else if (choice == 6) {
                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(
                    "select * from orders where order_status='pending'"
                );

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("order_id") + " " +
                        rs.getString("customer_name") + " " +
                        rs.getString("product_name") + " " +
                        rs.getInt("quantity") + " " +
                        rs.getDouble("total_amount") + " " +
                        rs.getString("order_status")
                    );
                }
            }

            else if (choice == 7) {
                System.out.println("enter order id:");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "delete from orders where order_id=? and order_status='cancelled'"
                );

                ps.setInt(1, id);

                ps.executeUpdate();
                System.out.println("cancelled order deleted");
            }

            else if (choice == 8) {
                con.close();
                sc.close();
                System.out.println("exited");
                break;
            }

            else {
                System.out.println("invalid choice");
            }
        }
    }
}
