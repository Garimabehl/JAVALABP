
import java.sql.*;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "Chitkara@2029";

        // Establishing JDBC Connection
        try (Connection con =
                     DriverManager.getConnection(url, username, password);

             Statement stmt = con.createStatement()) {

            System.out.println("Database Connected Successfully!");

            // Creating Student Table
            String createTable = "CREATE TABLE IF NOT EXISTS Student ("
                    + "id INT PRIMARY KEY, "
                    + "name VARCHAR(50), "
                    + "course VARCHAR(50), "
                    + "marks DOUBLE)";

            stmt.executeUpdate(createTable);

            System.out.println("Student Table Created Successfully!");

            // Inserting Records
            String insert1 = "INSERT INTO Student VALUES "
                    + "(101, 'Garima', 'CSE AIML', 90.5)";

            String insert2 = "INSERT INTO Student VALUES "
                    + "(102, 'Aman', 'CSE', 85.0)";

            String insert3 = "INSERT INTO Student VALUES "
                    + "(103, 'Rahul', 'IT', 88.5)";

            stmt.executeUpdate(insert1);
            stmt.executeUpdate(insert2);
            stmt.executeUpdate(insert3);

            System.out.println("Records Inserted Successfully!");

            // Selecting Records
            String select = "SELECT * FROM Student";

            try (ResultSet rs = stmt.executeQuery(select)) {

                System.out.println("\n--- STUDENT DETAILS ---");

                while (rs.next()) {

                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String course = rs.getString("course");
                    double marks = rs.getDouble("marks");

                    System.out.println("ID: " + id);
                    System.out.println("Name: " + name);
                    System.out.println("Course: " + course);
                    System.out.println("Marks: " + marks);
                    System.out.println("----------------------");
                }
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}

