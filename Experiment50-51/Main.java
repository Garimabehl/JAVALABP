
import java.util.*;
import java.util.function.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "Aman", 30000));
        list.add(new Employee(2, "Rahul", 45000));
        list.add(new Employee(3, "Garima", 50000));

        // Anonymous Comparator
        list.sort(new Comparator<Employee>() {
            public int compare(Employee a, Employee b) {
                return Double.compare(a.salary, b.salary);
            }
        });
        System.out.println("Anonymous Comparator: " + list);

        // Lambda Expression
        list.sort((a, b) -> Double.compare(b.salary, a.salary));
        System.out.println("Lambda: " + list);

        // Predicate: Filter
        Predicate<Employee> p = e -> e.salary > 35000;
        list.stream().filter(p).forEach(System.out::println);

        // Function: Transform
        Function<Employee, String> f = e -> e.name.toUpperCase();
        System.out.println(f.apply(list.get(0)));

        // Consumer: Display
        Consumer<Employee> c = System.out::println;
        list.forEach(c);

        // Supplier: Generate
        Supplier<Employee> s = () -> new Employee(4, "Neha", 40000);
        System.out.println("New Employee: " + s.get());
    }
}

