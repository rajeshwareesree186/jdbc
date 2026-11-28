
import java.sql.*;
import java.util.Scanner;

public class AttendanceManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/attendance_db",
                "root",
                "your_password"
            );

            int choice;

            do {
                System.out.println("\n1. Insert Attendance");
                System.out.println("2. Display All Attendance");
                System.out.println("3. Search by Student ID");
                System.out.println("4. Calculate Attendance Percentage");
                System.out.println("5. Update Attendance");
                System.out.println("6. Students Below 75%");
                System.out.println("7. Students Above 90%");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Attendance ID: ");
                        int aid = sc.nextInt();

                        System.out.print("Enter Student ID: ");
                        int sid = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Total Classes: ");
                        int total = sc.nextInt();

                        System.out.print("Enter Attended Classes: ");
                        int attended = sc.nextInt();

                        double percentage = (attended * 100.0) / total;

                        String insert = "insert into attendance values (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);

                        ps1.setInt(1, aid);
                        ps1.setInt(2, sid);
                        ps1.setString(3, name);
                        ps1.setInt(4, total);
                        ps1.setInt(5, attended);
                        ps1.setDouble(6, percentage);

                        ps1.executeUpdate();

                        System.out.println("Attendance inserted successfully.");
                        System.out.println("Attendance Percentage: " + percentage);

                        ps1.close();
                        break;

                    case 2:
                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(
                            "select * from attendance"
                        );

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("attendance_id") + " " +
                                rs1.getInt("student_id") + " " +
                                rs1.getString("student_name") + " " +
                                rs1.getInt("total_classes") + " " +
                                rs1.getInt("attended_classes") + " " +
                                rs1.getDouble("attendance_percentage")
                            );
                        }

                        rs1.close();
                        st1.close();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int searchId = sc.nextInt();

                        PreparedStatement ps2 = con.prepareStatement(
                            "select * from attendance where student_id = ?"
                        );

                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Student ID: " + rs2.getInt("student_id"));
                            System.out.println("Student Name: " + rs2.getString("student_name"));
                            System.out.println("Total Classes: " + rs2.getInt("total_classes"));
                            System.out.println("Attended Classes: " + rs2.getInt("attended_classes"));
                            System.out.println("Percentage: " + rs2.getDouble("attendance_percentage"));
                        } else {
                            System.out.println("Student not found.");
                        }

                        rs2.close();
                        ps2.close();
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        int calcId = sc.nextInt();

                        PreparedStatement ps3 = con.prepareStatement(
                            "select total_classes, attended_classes from attendance where student_id = ?"
                        );

                        ps3.setInt(1, calcId);

                        ResultSet rs3 = ps3.executeQuery();

                        if (rs3.next()) {
                            int t = rs3.getInt("total_classes");
                            int a = rs3.getInt("attended_classes");

                            double p = (a * 100.0) / t;

                            System.out.println("Attendance Percentage: " + p + "%");
                        } else {
                            System.out.println("Student not found.");
                        }

                        rs3.close();
                        ps3.close();
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();

                        String update = "update attendance set total_classes = total_classes + 1, attended_classes = attended_classes + 1 where student_id = ?";

                        PreparedStatement ps4 = con.prepareStatement(update);

                        ps4.setInt(1, updateId);

                        int rows = ps4.executeUpdate();

                        if (rows > 0) {
                            Statement st2 = con.createStatement();

                            st2.executeUpdate(
                                "update attendance set attendance_percentage = (attended_classes * 100.0) / total_classes where student_id = " + updateId
                            );

                            System.out.println("Attendance updated successfully.");
                            st2.close();
                        } else {
                            System.out.println("Student not found.");
                        }

                        ps4.close();
                        break;

                    case 6:
                        Statement st3 = con.createStatement();

                        ResultSet rs4 = st3.executeQuery(
                            "select * from attendance where attendance_percentage < 75"
                        );

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getString("student_name") + " " +
                                rs4.getDouble("attendance_percentage") + "%"
                            );
                        }

                        rs4.close();
                        st3.close();
                        break;

                    case 7:
                        Statement st4 = con.createStatement();

                        ResultSet rs5 = st4.executeQuery(
                            "select * from attendance where attendance_percentage > 90"
                        );

                        while (rs5.next()) {
                            System.out.println(
                                rs5.getString("student_name") + " " +
                                rs5.getDouble("attendance_percentage") + "%"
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
