import java.sql.*;
import java.util.Scanner;

public class BMS {
    public static void main(String[] args) {

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "system", "password");

            Scanner sc = new Scanner(System.in);
            System.out.println("Connected to Oracle Database Successfully!");

            while (true) {
                System.out.println("\n===== BANKING MENU =====");
                System.out.println("1. Add Customer");
                System.out.println("2. View Customers");
                System.out.println("3. Update Account Balance");
                System.out.println("4. Delete Customer");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        PreparedStatement ps1 = con.prepareStatement(
                                "INSERT INTO Customers VALUES (?, ?, ?, ?)");

                        System.out.print("Enter Customer ID: ");
                        ps1.setInt(1, sc.nextInt());
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        ps1.setString(2, sc.nextLine());

                        System.out.print("Enter Email: ");
                        ps1.setString(3, sc.nextLine());

                        System.out.print("Enter Phone: ");
                        ps1.setString(4, sc.nextLine());

                        ps1.executeUpdate();
                        System.out.println("Customer Added Successfully!");
                        break;

                    case 2:
                        Statement stmt = con.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM Customers");
                        System.out.println("\n--- Customer Records ---");
                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt(1) +
                                               ", Name: " + rs.getString(2) +
                                               ", Email: " + rs.getString(3) +
                                               ", Phone: " + rs.getString(4));
                        }
                        break;

                    case 3:
                        PreparedStatement ps2 = con.prepareStatement(
                                "UPDATE Accounts SET balance = balance + ? WHERE account_id = ?");

                        System.out.print("Enter Account ID: ");
                        ps2.setInt(2, sc.nextInt());

                        System.out.print("Enter Amount to Add: ");
                        ps2.setDouble(1, sc.nextDouble());

                        int rows = ps2.executeUpdate();
                        if (rows > 0)
                            System.out.println("Balance Updated Successfully!");
                        else
                            System.out.println("Account Not Found.");
                        break;

                    case 4:
                        PreparedStatement ps3 = con.prepareStatement(
                                "DELETE FROM Customers WHERE customer_id = ?");

                        System.out.print("Enter Customer ID to Delete: ");
                        ps3.setInt(1, sc.nextInt());
                        ps3.executeUpdate();
                        System.out.println("Customer Deleted Successfully!");
                        break;

                    case 5:
                        System.out.println("Exiting... Goodbye!");
                        con.close();
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice! Try Again.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
