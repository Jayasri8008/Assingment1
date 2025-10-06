package Assignment7;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeSorting {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Jayasri", 50000));
        employees.add(new Employee(2, "Nandini", 70000));
        employees.add(new Employee(3, "Anji", 60000));
        employees.add(new Employee(4,"Leela",80000));

        System.out.println("Before Sorting:");
        for(Employee e : employees) {
            System.out.println(e);
        }
        employees.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                // Sorting in ascending order of salary
                return Double.compare(e1.salary, e2.salary);
            }
        });
        System.out.println("\nAfter Sorting by Salary:");
        for(Employee e : employees) {
            System.out.println(e);
        }
    }
}
