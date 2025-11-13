import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Exercise3 {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("John", 30, 45000),
                new Employee("Alice", 25, 55000),
                new Employee("Bob", 35, 40000),
                new Employee("Emily", 28, 60000));

        boolean allEmployeesAbove25 = employees.stream().allMatch(e -> e.getAge() > 25);
        boolean noEmployeeBelow20 = employees.stream().noneMatch(e -> e.getAge() < 20);

        System.out.println("All employees above 25? " + allEmployeesAbove25);
        System.out.println("No employee below 20? " + noEmployeeBelow20);

        long numberOfEmployees = employees.stream().count();
        System.out.println("Number of employees: " + numberOfEmployees);

        Stream<Integer> infiniteStream = Stream.generate(() -> new Random().nextInt(100));
        infiniteStream.limit(5).forEach(System.out::println);
        employees.forEach(System.out::println);

        // !!!!!

        List<Employee> filteredEmployees = employees.stream()
                .filter(e -> e.getAge() >= 30)
                .sorted(Comparator.comparing(Employee::getFirstName))
                .toList();

        List<String> employeeNames = employees.stream()
                .map(Employee::getFirstName)
                .collect(Collectors.toList()); // or toList()

        System.out.println("Filtered and sorted employees over 30: " + filteredEmployees);
        System.out.println("Employee names: " + employeeNames);

        Comparator<Integer> ccss = Comparator.comparing((Integer n) -> n);
        System.out.println(ccss.compare(3,2));;
    }
}

class Employee {
    private String firstName;
    private int age;
    private double salary;

    public Employee(String firstName, int age, double salary) {
        this.firstName = firstName;
        this.age = age;
        this.salary = salary;
    }

    public String getFirstName() {
        return firstName;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "firstName='" + firstName + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }
}
