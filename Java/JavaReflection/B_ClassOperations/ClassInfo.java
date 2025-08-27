package JavaReflection.B_ClassOperations;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.Arrays;

abstract  class Employee implements Serializable,Cloneable {
    // Member variables (attributes)
    String name;
    int employeeId;
    double salary;

    public Employee(){
        this.name = "NOT GIVEN";
        this.employeeId = 000;
        this.salary = 000.00;
    }

    // Constructor to initialize an Employee object
    public Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: $" + salary);
    }

    @Override
    public Employee clone() {
        try {
            Employee clone = (Employee) super.clone();

            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
public class ClassInfo {
    public static void main(String[] args) {
        Class c = Employee.class;
        System.out.println("Class Name: " +c.getName());
        System.out.println("SuperClass name is: " + c.getSuperclass().getName());
        Arrays.stream(c.getInterfaces()).forEach(aClass -> System.out.println(aClass.getName()));
        System.out.println(Modifier.toString(c.getModifiers()));


    }
}
