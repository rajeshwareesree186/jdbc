
import java.sql.*;
import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/electricity",
                "root",
                "your_password"
            );

            int choice;

            do {
                System.out.println("\n1. Insert Bill");
                System.out.println("2. Display All Bills");
                System.out.println("3. Search Bill By ID");
                System.out.println("4. Display Unpaid Bills");
                System.out.println("5. Customers Consuming More Than 200 Units");
                System.out.println("6. Update Payment Status");
                System.out.println("7. Total Unpaid Amount");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Bill ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Units Consumed: ");
                        int units = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();

                        sc.nextLine();

                        System.out.print("Enter Payment Status: ");
                        String status = sc.nextLine();

                        String insert = "insert into electricity_bills values (?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);

                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setInt(3, units);
                        ps1.setDouble(4, amount);
                        ps1.setString(5, status);

                        ps1.executeUpdate();

                        System.out.println("Bill inserted successfully.");

                        ps1.close();
                        break;

                    case 2:
                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(
                            "select * from electricity_bills"
                        );

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("bill_id") + " " +
                                rs1.getString("customer_name") + " " +
                                rs1.getInt("units_consumed") + " " +
                                rs1.getDouble("amount") + " " +
                                rs1.getString("payment_status")
                            );
                        }

                        rs1.close();
                        st1.close();
                        break;

                    case 3:
                        System.out.print("Enter Bill ID: ");
                        int searchId = sc.nextInt();

                        PreparedStatement ps2 = con.prepareStatement(
                            "select * from electricity_bills where bill_id = ?"
                        );

                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Bill ID: " + rs2.getInt("bill_id"));
                            System.out.println("Customer: " + rs2.getString("customer_name"));
                            System.out.println("Units: " + rs2.getInt("units_consumed"));
                            System.out.println("Amount: " + rs2.getDouble("amount"));
                            System.out.println("Status: " + rs2.getString("payment_status"));
                        } else {
                            System.out.println("Bill not found.");
                        }

                        rs2.close();
                        ps2.close();
                        break;

                    case 4:
                        Statement st2 = con.createStatement();

                        ResultSet rs3 = st2.executeQuery(
                            "select * from electricity_bills where payment_status = 'unpaid'"
                        );

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("bill_id") + " " +
                                rs3.getString("customer_name") + " " +
                                rs3.getDouble("amount")
                            );
                        }

                        rs3.close();
                        st2.close();
                        break;

                    case 5:
                        Statement st3 = con.createStatement();

                        ResultSet rs4 = st3.executeQuery(
                            "select * from electricity_bills where units_consumed > 200"
                        );

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getString("customer_name") + " " +
                                rs4.getInt("units_consumed")
                            );
                        }

                        rs4.close();
                        st3.close();
                        break;

                    case 6:
                        System.out.print("Enter Bill ID: ");
                        int updateId = sc.nextInt();

                        PreparedStatement ps3 = con.prepareStatement(
                            "update electricity_bills set payment_status = 'paid' where bill_id = ?"
                        );

                        ps3.setInt(1, updateId);

                        int rows = ps3.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Payment status updated successfully.");
                        } else {
                            System.out.println("Bill not found.");
                        }

                        ps3.close();
                        break;

                    case 7:
                        Statement st4 = con.createStatement();

                        ResultSet rs5 = st4.executeQuery(
                            "select sum(amount) as total from electricity_bills where payment_status = 'unpaid'"
                        );

                        if (rs5.next()) {
                            System.out.println(
                                "Total Unpaid Amount: " + rs5.getDouble("total")
                            );
                        }

                        rs5.close();
                        st4.close();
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
