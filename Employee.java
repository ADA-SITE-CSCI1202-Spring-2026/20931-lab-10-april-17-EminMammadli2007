import java.util.*;
import java.util.function.Function;

public class Employee {
    String firstName;
    String lastName;
    double salary;

    // constructor
    public Employee(String firstName, String lastName, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    // getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getSalary() {
        return salary;
    }

    public static void main(String[] args) {

        List<Employee> list = new ArrayList<>();

        list.add(new Employee("Emin", "Pashayev", 1200));
        list.add(new Employee("John", "Smith", 1500));
        list.add(new Employee("Nick", "Green", 1000));

        Function<Employee, String> formatCard = e -> "Name: " + e.getLastName() + ", " + e.getFirstName() + " - Salary: $" + e.getSalary();

        Function<Employee, Double> salaryPicker = Employee::getSalary;

        for (Employee e : list){
            System.out.println(formatCard.apply(e));
            System.out.println("Salary only: " + salaryPicker.apply(e));
        }
    }
}