
import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "Chitkara@2029";

        Scanner sc = new Scanner(System.in);

        try (Connection con =
                     DriverManager.getConnection(url, username, password)) {

            System.out.println("Database Connected Successfully!");

            // Creating table
            try (Statement stmt = con.createStatement()) {
                stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Student (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "course VARCHAR(50), " +
                    "marks DOUBLE)"
                );
            }

            // INSERT operation
            System.out.println("\n--- INSERT STUDENT ---");

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            String insertQuery =
                "INSERT INTO Student VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps =
                     con.prepareStatement(insertQuery)) {

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, course);
                ps.setDouble(4, marks);

                int rows = ps.executeUpdate();

                System.out.println(rows + " row inserted successfully!");
            }

            // UPDATE operation
            System.out.println("\n--- UPDATE STUDENT ---");

            System.out.print("Enter ID to update: ");
            int updateId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String newName = sc.nextLine();

            System.out.print("Enter New Marks: ");
            double newMarks = sc.nextDouble();

            String updateQuery =
                "UPDATE Student SET name = ?, marks = ? WHERE id = ?";

            try (PreparedStatement ps =
                     con.prepareStatement(updateQuery)) {

                ps.setString(1, newName);
                ps.setDouble(2, newMarks);
                ps.setInt(3, updateId);

                int rows = ps.executeUpdate();

                System.out.println(rows + " row(s) updated!");
            }

            // DELETE operation
            System.out.println("\n--- DELETE STUDENT ---");

            System.out.print("Enter ID to delete: ");
            int deleteId = sc.nextInt();

            String deleteQuery =
                "DELETE FROM Student WHERE id = ?";

            try (PreparedStatement ps =
                     con.prepareStatement(deleteQuery)) {

                ps.setInt(1, deleteId);

                int rows = ps.executeUpdate();

                System.out.println(rows + " row(s) deleted!");
            }

            // SELECT operation
            System.out.println("\n--- ALL STUDENT RECORDS ---");

            String selectQuery = "SELECT * FROM Student";

            try (Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(selectQuery)) {

                while (rs.next()) {

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Course: " + rs.getString("course"));
                    System.out.println("Marks: " + rs.getDouble("marks"));

                    System.out.println("----------------------");
                }
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        } finally {
            sc.close();
        }
    }
}
