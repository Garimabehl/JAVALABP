
import java.sql.*;
import java.util.*;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + marks;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student_db", "root", "your_password");

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Student");

        ArrayList<Student> list = new ArrayList<>();

        while (rs.next()) {
            Student s = new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getDouble("marks")
            );
            list.add(s);
        }

        System.out.println("Student Records:");
        for (Student s : list)
            System.out.println(s);

        con.close();
    }
}

