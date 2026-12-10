
import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name,
             String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " +
               department + " Rs." + salary;
    }
}

public class EmployeeInsights {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Amit", "IT", 50000),
            new Employee(2, "Rahul", "HR", 30000),
            new Employee(3, "Priya", "IT", 70000),
            new Employee(4, "Sneha", "Finance", 45000),
            new Employee(5, "Rohan", "HR", 35000),
            new Employee(6, "Neha", "IT", 60000)
        );

        // Average salary per department
        System.out.println("--- AVERAGE SALARY ---");

        Map<String, Double> averageSalary =
            employees.stream().collect(
                Collectors.groupingBy(
                    e -> e.department,
                    Collectors.averagingDouble(
                        e -> e.salary
                    )
                )
            );

        averageSalary.forEach((dept, avg) ->
            System.out.println(dept + ": Rs." + avg)
        );

        // Department-wise employee count
        Map<String, Long> count =
            employees.stream().collect(
                Collectors.groupingBy(
                    e -> e.department,
                    Collectors.counting()
                )
            );

        System.out.println("\n--- DEPARTMENT HEADCOUNT ---");
        count.forEach((dept, total) ->
            System.out.println(dept + ": " + total)
        );

        // Highest and lowest headcount
        String highest = count.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .get().getKey();

        String lowest = count.entrySet().stream()
            .min(Map.Entry.comparingByValue())
            .get().getKey();

        System.out.println("Highest Headcount: " + highest);
        System.out.println("Lowest Headcount: " + lowest);

        // Filter employees by salary
        double threshold = 40000;

        System.out.println("\n--- EMPLOYEES ABOVE Rs." +
                           threshold + " ---");

        employees.stream()
            .filter(e -> e.salary > threshold)
            .forEach(System.out::println);
    }
}
