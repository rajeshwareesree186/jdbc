
import java.sql.*;
import java.util.Scanner;

public class EmployeeReport {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company",
                "root",
                "your_password"
            );

            int choice;

            do {
                System.out.println("\n1. Display Employees by Department");
                System.out.println("2. Count Employees in Each Department");
                System.out.println("3. Average Salary");
                System.out.println("4. Employees Above Department Average");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        PreparedStatement ps1 = con.prepareStatement(
                            "select * from employees where department = ?"
                        );

                        ps1.setString(1, dept);

                        ResultSet rs1 = ps1.executeQuery();

                        boolean found = false;

                        while (rs1.next()) {
                            found = true;

                            System.out.println(
                                rs1.getInt("employee_id") + " " +
                                rs1.getString("employee_name") + " " +
                                rs1.getString("department") + " " +
                                rs1.getDouble("salary")
                            );
                        }

                        if (!found) {
                            System.out.println("No employees found.");
                        }

                        rs1.close();
                        ps1.close();
                        break;

                    case 2:
                        Statement st1 = con.createStatement();

                        ResultSet rs2 = st1.executeQuery(
                            "select department, count(*) as total_employees from employees group by department"
                        );

                        while (rs2.next()) {
                            System.out.println(
                                rs2.getString("department") + " " +
                                rs2.getInt("total_employees")
                            );
                        }

                        rs2.close();
                        st1.close();
                        break;

                    case 3:
                        Statement st2 = con.createStatement();

                        ResultSet rs3 = st2.executeQuery(
                            "select avg(salary) as average_salary from employees"
                        );

                        if (rs3.next()) {
                            System.out.println(
                                "Average Salary: " +
                                rs3.getDouble("average_salary")
                            );
                        }

                        rs3.close();
                        st2.close();
                        break;

                    case 4:
                        Statement st3 = con.createStatement();

                        ResultSet rs4 = st3.executeQuery(
                            "select * from employees e where salary > (select avg(salary) from employees where department = e.department)"
                        );

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("employee_id") + " " +
                                rs4.getString("employee_name") + " " +
                                rs4.getString("department") + " " +
                                rs4.getDouble("salary")
                            );
                        }

                        rs4.close();
                        st3.close();
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 5);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
