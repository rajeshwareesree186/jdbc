
import java.sql.*;
import java.util.Scanner;
import java.security.MessageDigest;

public class LoginAuthentication {

    public static String hashPassword(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] bytes = md.digest(password.getBytes("UTF-8"));

        StringBuilder sb = new StringBuilder();

        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/login_db",
                "root",
                "your_password"
            );

            int choice;

            do {
                System.out.println("\n1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter User ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Username: ");
                        String username = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String password = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        String hashedPassword = hashPassword(password);

                        String insert = "insert into users values (?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);

                        ps1.setInt(1, id);
                        ps1.setString(2, username);
                        ps1.setString(3, hashedPassword);
                        ps1.setString(4, email);

                        int rows = ps1.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Registration successful.");
                        }

                        ps1.close();
                        break;

                    case 2:
                        sc.nextLine();

                        System.out.print("Enter Username: ");
                        String loginUser = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String loginPassword = sc.nextLine();

                        String loginHash = hashPassword(loginPassword);

                        String query = "select * from users where username = ? and password = ?";

                        PreparedStatement ps2 = con.prepareStatement(query);

                        ps2.setString(1, loginUser);
                        ps2.setString(2, loginHash);

                        ResultSet rs = ps2.executeQuery();

                        if (rs.next()) {
                            System.out.println("Login successful. Welcome " + loginUser);
                        } else {
                            System.out.println("Invalid username or password.");
                        }

                        rs.close();
                        ps2.close();
                        break;

                    case 3:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 3);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
