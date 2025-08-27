package JavaReflection.C_Variable;

import JavaReflection.Z.Employee;

import java.lang.reflect.Field;
import java.util.Scanner;

public class VariableOperation {
    public static void main(String[] args) {
        Employee employee = new Employee("Sayan",56,600);
        Class c = employee.getClass();


        System.out.println("Before: " + employee);

// Change Salary During Runtime
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter new salary: ");
        double newSalary = scanner.nextDouble();
        scanner.close();

        try {
            Field field = c.getDeclaredField("bonus");
            field.setAccessible(true);      // allow access to private field
            field.set(employee, newSalary); // modify the actual employee object

        } catch (NoSuchFieldException no) {
            System.out.println("No Fields Available");
        } catch (IllegalAccessException e) {
            System.out.println("Illegal Access Exception");
        }

        System.out.println("After: " + employee);

    }
}
