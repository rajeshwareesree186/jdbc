
import java.sql.*;
import java.util.Scanner;

public class CustomerPurchaseReport {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shopping_db";
        String username = "root";
        String password = "your_password";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            int choice;

            do {
                System.out.println("\n1. display customer purchase details");
                System.out.println("2. display all customers");
                System.out.println("3. display total orders for each customer");
                System.out.println("4. exit");
                System.out.print("enter your choice: ");
                choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("enter customer id (0 for all customers): ");
                    int id = sc.nextInt();

                    String sql = "select c.customer_name, p.product_name, o.quantity, p.price, o.quantity * p.price as total_amount " +
                                 "from customers c " +
                                 "inner join orders o on c.customer_id = o.customer_id " +
                                 "inner join products p on o.product_id = p.product_id " +
                                 "where c.customer_id = ? or ? = 0";

                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setInt(1, id);
                    ps.setInt(2, id);

                    ResultSet rs = ps.executeQuery();

                    boolean found = false;

                    while (rs.next()) {
                        found = true;
                        System.out.println("customer: " + rs.getString("customer_name"));
                        System.out.println("product: " + rs.getString("product_name"));
                        System.out.println("quantity: " + rs.getInt("quantity"));
                        System.out.println("price: " + rs.getDouble("price"));
                        System.out.println("total amount: " + rs.getDouble("total_amount"));
                        System.out.println("----------------------");
                    }

                    if (!found) {
                        System.out.println("no purchase records found");
                    }

                    rs.close();
                    ps.close();
                }

                else if (choice == 2) {
                    String sql = "select c.customer_id, c.customer_name, p.product_name, o.quantity " +
                                 "from customers c " +
                                 "left join orders o on c.customer_id = o.customer_id " +
                                 "left join products p on o.product_id = p.product_id";

                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println("customer id: " + rs.getInt("customer_id"));
                        System.out.println("customer name: " + rs.getString("customer_name"));
                        System.out.println("product: " + rs.getString("product_name"));
                        System.out.println("quantity: " + rs.getObject("quantity"));
                        System.out.println("----------------------");
                    }

                    rs.close();
                    ps.close();
                }

                else if (choice == 3) {
                    String sql = "select c.customer_id, c.customer_name, count(o.order_id) as total_orders " +
                                 "from customers c " +
                                 "left join orders o on c.customer_id = o.customer_id " +
                                 "group by c.customer_id, c.customer_name";

                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println("customer id: " + rs.getInt("customer_id"));
                        System.out.println("customer name: " + rs.getString("customer_name"));
                        System.out.println("total orders: " + rs.getInt("total_orders"));
                        System.out.println("----------------------");
                    }

                    rs.close();
                    ps.close();
                }

                else if (choice == 4) {
                    System.out.println("program ended");
                }

                else {
                    System.out.println("invalid choice");
                }

            } while (choice != 4);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
