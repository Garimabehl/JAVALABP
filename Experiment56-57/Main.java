
import java.util.*;
import java.util.stream.*;

class Student {
    int id, marks;
    String name, course;

    Student(int id, String name, String course, int marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Student> list = Arrays.asList(
            new Student(1, "Aman", "CSE", 85),
            new Student(2, "Rahul", "IT", 40),
            new Student(3, "Garima", "CSE", 90),
            new Student(4, "Neha", "IT", 30)
        );

        // toList()
        List<Student> students = list.stream().collect(Collectors.toList());
        System.out.println("Total Students: " + students.size());

        // toSet()
        Set<String> courses = list.stream()
            .map(s -> s.course).collect(Collectors.toSet());
        System.out.println("Courses: " + courses);

        // joining()
        String names = list.stream()
            .map(s -> s.name).collect(Collectors.joining(", "));
        System.out.println("Names: " + names);

        // groupingBy()
        System.out.println("Group By Course: " +
            list.stream().collect(Collectors.groupingBy(s -> s.course,
                Collectors.mapping(s -> s.name, Collectors.toList()))));

        // partitioningBy()
        System.out.println("Pass/Fail: " +
            list.stream().collect(Collectors.partitioningBy(s -> s.marks >= 40)));

        // counting()
        System.out.println("Count: " +
            list.stream().collect(Collectors.counting()));

        // summarizingDouble()
        DoubleSummaryStatistics stats = list.stream()
            .collect(Collectors.summarizingDouble(s -> s.marks));

        System.out.println("Average: " + stats.getAverage());
        System.out.println("Minimum: " + stats.getMin());
        System.out.println("Maximum: " + stats.getMax());
    }
}

