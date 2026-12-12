
import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student_db", "root", "Chitkara@2029");

        Scanner sc = new Scanner(System.in);
        Statement st = con.createStatement();

        st.executeUpdate("CREATE TABLE IF NOT EXISTS Student(id INT PRIMARY KEY, name VARCHAR(50), marks DOUBLE)");

        int ch;
        do {
            System.out.println("\n1.Add 2.Display 3.Search 4.Update 5.Delete 6.Exit");
            ch = sc.nextInt();

            PreparedStatement ps;

            switch (ch) {
                case 1:
                    ps = con.prepareStatement("INSERT INTO Student VALUES(?,?,?)");
                    System.out.print("ID, Name, Marks: ");
                    ps.setInt(1, sc.nextInt());
                    ps.setString(2, sc.next());
                    ps.setDouble(3, sc.nextDouble());
                    ps.executeUpdate();
                    System.out.println("Added!");
                    break;

                case 2:
                    ResultSet rs = st.executeQuery("SELECT * FROM Student");
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " +
                            rs.getString(2) + " " + rs.getDouble(3));
                    break;

                case 3:
                    ps = con.prepareStatement("SELECT * FROM Student WHERE id=?");
                    System.out.print("Enter ID: ");
                    ps.setInt(1, sc.nextInt());
                    rs = ps.executeQuery();
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3));
                    break;

                case 4:
                    ps = con.prepareStatement("UPDATE Student SET marks=? WHERE id=?");
                    System.out.print("New Marks and ID: ");
                    ps.setDouble(1, sc.nextDouble());
                    ps.setInt(2, sc.nextInt());
                    System.out.println(ps.executeUpdate() + " updated");
                    break;

                case 5:
                    ps = con.prepareStatement("DELETE FROM Student WHERE id=?");
                    System.out.print("Enter ID: ");
                    ps.setInt(1, sc.nextInt());
                    System.out.println(ps.executeUpdate() + " deleted");
                    break;

                case 6:
                    System.out.println("Exit!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (ch != 6);

        con.close();
        sc.close();
    }
}
