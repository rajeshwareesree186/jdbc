
import java.sql.*;
import java.util.Scanner;

public class PatientManagement {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/hospital",
            "root",
            "your_password"
        );

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. register patient");
            System.out.println("2. display all patients");
            System.out.println("3. search patient by id");
            System.out.println("4. search patients by disease");
            System.out.println("5. update doctor");
            System.out.println("6. delete patient");
            System.out.println("7. display patients by doctor");
            System.out.println("8. exit");

            System.out.println("enter choice:");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("enter patient id:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("enter patient name:");
                String name = sc.nextLine();

                System.out.println("enter age:");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.println("enter disease:");
                String disease = sc.nextLine();

                System.out.println("enter doctor name:");
                String doctor = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "insert into patients values(?,?,?,?,?)"
                );

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setInt(3, age);
                ps.setString(4, disease);
                ps.setString(5, doctor);

                ps.executeUpdate();
                System.out.println("patient registered successfully");
            }

            else if (choice == 2) {
                PreparedStatement ps = con.prepareStatement(
                    "select * from patients"
                );

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("patient_id") + " " +
                        rs.getString("patient_name") + " " +
                        rs.getInt("age") + " " +
                        rs.getString("disease") + " " +
                        rs.getString("doctor_name")
                    );
                }
            }

            else if (choice == 3) {
                System.out.println("enter patient id:");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "select * from patients where patient_id=?"
                );

                ps.setInt(1, id);

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("patient_id") + " " +
                        rs.getString("patient_name") + " " +
                        rs.getInt("age") + " " +
                        rs.getString("disease") + " " +
                        rs.getString("doctor_name")
                    );
                }
            }

            else if (choice == 4) {
                System.out.println("enter disease name:");
                String disease = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "select * from patients where disease=?"
                );

                ps.setString(1, disease);

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("patient_id") + " " +
                        rs.getString("patient_name") + " " +
                        rs.getInt("age") + " " +
                        rs.getString("doctor_name")
                    );
                }
            }

            else if (choice == 5) {
                System.out.println("enter patient id:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("enter new doctor name:");
                String doctor = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "update patients set doctor_name=? where patient_id=?"
                );

                ps.setString(1, doctor);
                ps.setInt(2, id);

                ps.executeUpdate();
                System.out.println("doctor updated successfully");
            }

            else if (choice == 6) {
                System.out.println("enter patient id:");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "delete from patients where patient_id=?"
                );

                ps.setInt(1, id);

                ps.executeUpdate();
                System.out.println("patient record deleted");
            }

            else if (choice == 7) {
                System.out.println("enter doctor name:");
                String doctor = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "select * from patients where doctor_name=?"
                );

                ps.setString(1, doctor);

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("patient_id") + " " +
                        rs.getString("patient_name") + " " +
                        rs.getInt("age") + " " +
                        rs.getString("disease") + " " +
                        rs.getString("doctor_name")
                    );
                }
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
