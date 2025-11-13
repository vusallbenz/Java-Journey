import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class BestExercise {
    public static void main(String[] args) {
        List<Integer> listOfIntegers = new ArrayList<>(Arrays.asList(2, 3, 4, 5, 6));

        List<Integer> updatedList = listOfIntegers.stream().filter(n -> n % 2 != 0).collect(Collectors.toList());

        System.out.println(updatedList);

        List<Person> personList = new ArrayList<>();

        personList.add(new Person("Alice", 25, "New York"));
        personList.add(new Person("Bob", 30, "Los Angeles"));
        personList.add(new Person("Charlie", 22, "Baku"));
        personList.add(new Person("Ad", 32, "Baku"));

        List<Person> updatedPersonList = personList.stream().filter(p -> p.getAge() > 30 && p.getCity() == "Baku")
                .collect(Collectors.toList());

        System.out.println(updatedPersonList);

        List<String> listOfStrings = Arrays.asList("baba", "book", "no", "Adada");

        int sumOfLengthOfStrings = listOfStrings.stream().mapToInt(String::length).sum();

        System.out.println(sumOfLengthOfStrings);

        List<Person> sortedPersonList = personList.stream().sorted(Comparator.comparing(Person::getAge))
                .sorted(Comparator.comparing(Person::getName)).toList();

        System.out.println(sortedPersonList.toString());

        List<Double> listOfDoubles = new ArrayList<>();

        // Add some double values to the list
        listOfDoubles.add(1.23);
        listOfDoubles.add(4.56);
        listOfDoubles.add(7.89);
        listOfDoubles.add(3.14);
        listOfDoubles.add(2.71);

        double average = listOfDoubles.stream()
                .mapToDouble(Double::doubleValue) // Convert to DoubleStream
                .average() // Calculate the average (returns OptionalDouble)
                .orElse(0.0); // Provide a default value in case the list is empty

        System.out.println(average);

        List<String> updatedListOfStrings = listOfStrings.stream().filter(s -> s.charAt(0) == 'A')
                .map(String::toUpperCase).toList();

        System.out.println(updatedListOfStrings);

        Employee employee1 = new Employee("John Doe", "HR", 5000.0);
        Employee employee2 = new Employee("Alice Johnson", "Marketing", 6000.0);
        Employee employee3 = new Employee("Bob Smith", "Engineering", 700.0);
        Employee employee4 = new Employee("Mary Lee", "HR", 500.0);
        Employee employee5 = new Employee("David Wang", "HR", 8000.0);

        List<Employee> employeeList = new ArrayList<>(
                Arrays.asList(employee1, employee2, employee3, employee4, employee5));

        double sumOfSalaries = employeeList.stream()
                .filter(employee -> "HR".equals(employee.getDepartment()) && employee.getSalary() < 1000.0)
                .mapToDouble(Employee::getSalary).sum();

        System.out.println(sumOfSalaries);

        Optional<Integer> maxValue = listOfIntegers.stream().max(Integer::compare);
        System.out.println(maxValue.get());

        Optional<String> firstStringWithApple = listOfStrings.stream()
                .filter(str -> str.contains("apple"))
                .findFirst();

        System.out.println(firstStringWithApple.get());
        List<Person> ppersonList = Arrays.asList(
                new Person("Alice", 25, "New York"),
                new Person("Bob", 30, "Los Angeles"),
                new Person("Charlie", 28, "Chicago"),
                new Person("David", 35, "New York"),
                new Person("Eve", 22, "Los Angeles"));

        Map<String, Person> personMap = ppersonList.stream().collect(Collectors.toMap(Person :: getName, p -> p));

        System.out.println(personMap);

    }
}

class Person {
    private String name;
    private int age;
    private String city;

    public Person(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + ", city=" + city + "]";
    }

}

class Employee {
    private String name;
    private String department;
    private double salary;

    // Constructor
    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // toString method to display Employee information
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}
