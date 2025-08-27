package JavaReflection.A_CreateClass;

import java.io.Serializable;

class Employee implements Serializable,Cloneable {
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
public class ClassDemo {
    public static void main(String[] args) throws ClassNotFoundException {

        // Way 1: Using Static Method for all class
        Class employee = Class.forName("JavaReflection.A_CreateClass.Employee");
        System.out.println(employee.getName());

        // Way 2 : Get Access From Object
        Employee employee1 = new Employee();
        System.out.println(employee1.getClass().getName());

        // Way 3 : Direct Access From ClassName
        System.out.println(Employee.class.getName());
    }
}
