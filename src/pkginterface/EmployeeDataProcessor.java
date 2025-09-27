package pkginterface;


import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private int age;
    private String department;
    private double salary;

    public Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
}

public class EmployeeDataProcessor {
    public static void main(String[] args) {
        // 1. Create dataset (List of Employees)
        List<Employee> employees = Arrays.asList(
                new Employee("Alice Johnson", 28, "IT", 70000),
                new Employee("Bob Smith", 35, "HR", 55000),
                new Employee("Charlie Brown", 40, "Finance", 80000),
                new Employee("Diana Prince", 32, "IT", 75000),
                new Employee("Ethan Hunt", 45, "Management", 95000)
        );

        // 2. Function Interface to get "Name - Department"
        Function<Employee, String> nameDeptFunction =
                emp -> emp.getName() + " - " + emp.getDepartment();

        // 3. Generate new collection of concatenated strings using streams
        List<String> nameDeptList = employees.stream()
                .map(nameDeptFunction)
                .collect(Collectors.toList());

        // Output concatenated strings
        System.out.println("Employee Name and Department:");
        nameDeptList.forEach(System.out::println);

        // 4. Calculate average salary of all employees
        double avgSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        System.out.println("\nAverage Salary of All Employees: $" + avgSalary);

        // 5. Filter employees above age threshold (e.g., > 30)
        int ageThreshold = 30;
        List<Employee> filteredEmployees = employees.stream()
                .filter(emp -> emp.getAge() > ageThreshold)
                .collect(Collectors.toList());

        System.out.println("\nEmployees above age " + ageThreshold + ":");
        filteredEmployees.forEach(emp ->
                System.out.println(emp.getName() + " - Age: " + emp.getAge())
        );
    }
}
