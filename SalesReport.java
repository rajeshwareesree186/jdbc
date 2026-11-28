
import java.sql.*;
import java.util.Scanner;

public class SalesReport {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sales_db",
                "root",
                "your_password"
            );

            int choice;

            do {
                System.out.println("\n1. Display All Sales");
                System.out.println("2. Total Revenue");
                System.out.println("3. Average Sales Amount");
                System.out.println("4. Highest Sales Amount");
                System.out.println("5. Lowest Sales Amount");
                System.out.println("6. Total Transactions");
                System.out.println("7. Sales by Date");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(
                            "select * from sales"
                        );

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("sale_id") + " " +
                                rs1.getString("product_name") + " " +
                                rs1.getInt("quantity") + " " +
                                rs1.getDouble("amount") + " " +
                                rs1.getDate("sale_date")
                            );
                        }

                        rs1.close();
                        st1.close();
                        break;

                    case 2:
                        Statement st2 = con.createStatement();

                        ResultSet rs2 = st2.executeQuery(
                            "select sum(amount) as total_revenue from sales"
                        );

                        if (rs2.next()) {
                            System.out.println(
                                "Total Revenue: " +
                                rs2.getDouble("total_revenue")
                            );
                        }

                        rs2.close();
                        st2.close();
                        break;

                    case 3:
                        Statement st3 = con.createStatement();

                        ResultSet rs3 = st3.executeQuery(
                            "select avg(amount) as average_amount from sales"
                        );

                        if (rs3.next()) {
                            System.out.println(
                                "Average Sales Amount: " +
                                rs3.getDouble("average_amount")
                            );
                        }

                        rs3.close();
                        st3.close();
                        break;

                    case 4:
                        Statement st4 = con.createStatement();

                        ResultSet rs4 = st4.executeQuery(
                            "select max(amount) as highest_amount from sales"
                        );

                        if (rs4.next()) {
                            System.out.println(
                                "Highest Sales Amount: " +
                                rs4.getDouble("highest_amount")
                            );
                        }

                        rs4.close();
                        st4.close();
                        break;

                    case 5:
                        Statement st5 = con.createStatement();

                        ResultSet rs5 = st5.executeQuery(
                            "select min(amount) as lowest_amount from sales"
                        );

                        if (rs5.next()) {
                            System.out.println(
                                "Lowest Sales Amount: " +
                                rs5.getDouble("lowest_amount")
                            );
                        }

                        rs5.close();
                        st5.close();
                        break;

                    case 6:
                        Statement st6 = con.createStatement();

                        ResultSet rs6 = st6.executeQuery(
                            "select count(*) as total_transactions from sales"
                        );

                        if (rs6.next()) {
                            System.out.println(
                                "Total Transactions: " +
                                rs6.getInt("total_transactions")
                            );
                        }

                        rs6.close();
                        st6.close();
                        break;

                    case 7:
                        sc.nextLine();

                        System.out.print("Enter Date (yyyy-mm-dd): ");
                        String date = sc.nextLine();

                        PreparedStatement ps = con.prepareStatement(
                            "select * from sales where sale_date = ?"
                        );

                        ps.setDate(1, Date.valueOf(date));

                        ResultSet rs7 = ps.executeQuery();

                        boolean found = false;

                        while (rs7.next()) {
                            found = true;

                            System.out.println(
                                rs7.getInt("sale_id") + " " +
                                rs7.getString("product_name") + " " +
                                rs7.getInt("quantity") + " " +
                                rs7.getDouble("amount") + " " +
                                rs7.getDate("sale_date")
                            );
                        }

                        if (!found) {
                            System.out.println("No sales found for this date.");
                        }

                        rs7.close();
                        ps.close();
                        break;

                    case 8:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 8);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
