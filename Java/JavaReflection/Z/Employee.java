package JavaReflection.Z;

import java.io.Serializable;

public class Employee implements Serializable, Cloneable {
    // Member variables
    protected String name;
    public int employeeId;
    private double salary;
    private final double bonus = 500;

    public Employee() {
        this.name = "NOT GIVEN";
        this.employeeId = 0;
        this.salary = 0.0;
    }

    public Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    // Non-static, non-parameter method
    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: $" + salary);
    }

    // Static method with parameters
    public static double calculateAnnualSalary(double monthlySalary) {
        return monthlySalary * 12;
    }

    // Static method with parameters
    public static void dumbCall(double monthlySalary,String name) {
        System.out.println("Dumb");
    }

    // Method throwing exception
    public void riskyOperation() throws Exception {
        if (salary < 0) throw new Exception("Salary cannot be negative!");
        System.out.println("Salary is valid: " + salary);
    }

    // Private method
    private String getSecretCode() {
        return "SECRET123";
    }

    // Protected method with parameters
    protected void updateSalary(double newSalary) {
        this.salary = newSalary;
    }

    // Final method
    public final String getName() {
        return this.name;
    }

    // Synchronized method
    public synchronized void synchronizedOperation() {
        System.out.println("Performing synchronized operation...");
    }

    @Override
    public Employee clone() {
        try {
            return (Employee) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", employeeId=" + employeeId +
                ", salary=" + salary +
                ", bonus=" + bonus +
                '}';
    }
}
