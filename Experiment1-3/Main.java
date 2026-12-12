
import java.util.*;

class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("----------------------");
    }
}

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static HashSet<Integer> studentIDs = new HashSet<>();
    static HashMap<Integer, Student> studentMap = new HashMap<>();

    // Add Student
    static void addStudent(int rollNo, String name, double marks) {
        if (studentIDs.contains(rollNo)) {
            System.out.println("Student ID already exists!");
            return;
        }

        Student s = new Student(rollNo, name, marks);

        students.add(s);
        studentIDs.add(rollNo);
        studentMap.put(rollNo, s);

        System.out.println("Student Added Successfully!");
    }

    // Display Students
    static void displayStudents() {
        for (Student s : students) {
            s.display();
        }
    }

    // Search Student
    static void searchStudent(int rollNo) {
        Student s = studentMap.get(rollNo);

        if (s != null) {
            System.out.println("Student Found:");
            s.display();
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Update Student
    static void updateStudent(int rollNo, String name, double marks) {
        Student s = studentMap.get(rollNo);

        if (s != null) {
            s.name = name;
            s.marks = marks;
            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Delete Student
    static void deleteStudent(int rollNo) {
        Student s = studentMap.remove(rollNo);

        if (s != null) {
            students.remove(s);
            studentIDs.remove(rollNo);
            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Sort Students by Marks
    static void sortStudents() {
        students.sort(Comparator.comparingDouble(s -> s.marks));

        System.out.println("Students Sorted by Marks:");
        displayStudents();
    }

    public static void main(String[] args) {

        addStudent(101, "Aman", 85.5);
        addStudent(102, "Rahul", 92.0);
        addStudent(103, "Priya", 78.5);

        System.out.println("\n--- DISPLAY STUDENTS ---");
        displayStudents();

        System.out.println("\n--- SEARCH STUDENT ---");
        searchStudent(102);

        System.out.println("\n--- UPDATE STUDENT ---");
        updateStudent(101, "Aman Sharma", 95.0);

        System.out.println("\n--- DELETE STUDENT ---");
        deleteStudent(103);

        System.out.println("\n--- SORT STUDENTS ---");
        sortStudents();
    }
}
