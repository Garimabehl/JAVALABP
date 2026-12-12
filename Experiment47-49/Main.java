
import java.sql.*;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";

        try (Connection con = DriverManager.getConnection(
                url, "root", "Chitkara@2029")) {

            con.setAutoCommit(false);

            try {
                Statement st = con.createStatement();

                // Deduct money
                st.executeUpdate(
                    "UPDATE Account SET balance = balance - 500 WHERE id = 1");

                // Add money
                st.executeUpdate(
                    "UPDATE Account SET balance = balance + 500 WHERE id = 2");

                con.commit();
                System.out.println("Transaction Successful!");

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Transaction Failed! Rollback Done.");
                System.out.println("SQL State: " + e.getSQLState());
                System.out.println("Error Code: " + e.getErrorCode());
                System.out.println("Message: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
