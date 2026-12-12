
import java.util.*;


public class Main {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(10, 20, 30, 20, 40, 50);

        System.out.println("Filter: " +
            nums.stream().filter(n -> n > 20).toList());

        System.out.println("Map: " +
            nums.stream().map(n -> n * 2).toList());

        System.out.println("Sorted: " +
            nums.stream().sorted().toList());

        System.out.println("Distinct: " +
            nums.stream().distinct().toList());

        System.out.println("Limit: " +
            nums.stream().limit(3).toList());

        System.out.println("Skip: " +
            nums.stream().skip(2).toList());

        System.out.println("Count: " + nums.stream().count());

        System.out.println("Min: " + nums.stream().min(Integer::compare).get());

        System.out.println("Max: " + nums.stream().max(Integer::compare).get());

        System.out.println("First: " + nums.stream().findFirst().get());

        System.out.println("Any Match: " +
            nums.stream().anyMatch(n -> n > 40));

        System.out.println("Sum: " +
            nums.stream().reduce(0, Integer::sum));

        // Conventional loop
        int sum = 0;
        for (int n : nums)
            sum += n;

        System.out.println("Loop Sum: " + sum);
    }
}

