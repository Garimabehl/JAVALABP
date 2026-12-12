
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = "root";
        String pass = "Chitkara@2029";

        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            System.out.println("Database Connected!");

            // INSERT
            String insert = "INSERT INTO Student VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insert);

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, course);
            ps.setDouble(4, marks);

            System.out.println(ps.executeUpdate() + " row inserted!");

            // SEARCH
            System.out.print("Enter ID to search: ");
            int searchId = sc.nextInt();

            ps = con.prepareStatement(
                "SELECT * FROM Student WHERE id = ?");

            ps.setInt(1, searchId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println(rs.getInt("id") + " "
                            + rs.getString("name") + " "
                            + rs.getString("course") + " "
                            + rs.getDouble("marks"));
                } else {
                    System.out.println("Student Not Found!");
                }
            }

            // UPDATE
            System.out.print("Enter ID to update: ");
            int updateId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter new name: ");
            String newName = sc.nextLine();

            ps = con.prepareStatement(
                "UPDATE Student SET name = ? WHERE id = ?");

            ps.setString(1, newName);
            ps.setInt(2, updateId);

            System.out.println(ps.executeUpdate() + " row updated!");

            // String concatenation comparison
            String query = "SELECT * FROM Student WHERE id = " + id;
            System.out.println("Concatenation: " + query);
            System.out.println("PreparedStatement uses ? placeholders.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
