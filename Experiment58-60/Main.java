
import java.io.*;
import java.util.*;

class Box<T> {
    T value;

    void store(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}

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
        return id + "," + name + "," + marks;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        // Generics
        Box<String> b1 = new Box<>();
        b1.store("Hello");
        System.out.println(b1.get());

        Box<Integer> b2 = new Box<>();
        b2.store(100);
        System.out.println(b2.get());

        Box<Student> b3 = new Box<>();
        b3.store(new Student(1, "Aman", 85));
        System.out.println(b3.get());

        // Create input CSV file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("students.csv"))) {
            bw.write("1,Aman,85\n2,Garima,90\n3,Rahul,75");
        }

        ArrayList<Student> list = new ArrayList<>();

        // Read and validate CSV
        try (BufferedReader br = new BufferedReader(new FileReader("students.csv"))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 3) {
                    try {
                        int id = Integer.parseInt(data[0].trim());
                        String name = data[1].trim();
                        double marks = Double.parseDouble(data[2].trim());

                        if (!name.isEmpty() && marks >= 0 && marks <= 100)
                            list.add(new Student(id, name, marks));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid record: " + line);
                    }
                }
            }
        }

        // Search and update
        for (Student s : list) {
            if (s.id == 2) {
                s.marks = 95;
                System.out.println("Student Updated!");
            }
        }

        // Write updated records
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("updated.csv"))) {
            for (Student s : list) {
                bw.write(s.toString());
                bw.newLine();
            }
        }

        System.out.println("Updated Records:");
        for (Student s : list)
            System.out.println(s);

        System.out.println("Data saved in updated.csv");
    }
}
