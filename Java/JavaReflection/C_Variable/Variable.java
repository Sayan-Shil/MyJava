package JavaReflection.C_Variable;

import JavaReflection.Z.Employee;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class Variable {


    public static void main(String[] args) {
        Employee employee = new Employee();
        Class c  = employee.getClass();

        Field[] fields = c.getFields();
        Field[] particularFields = c.getDeclaredFields();

        Arrays.stream(fields).forEach(field -> System.out.println(field.getName()));
        Arrays.stream(particularFields).forEach(field -> System.out.println(field.getName()));

        // Checking Types
        Arrays.stream(particularFields).forEach(field -> {
            System.out.print(field.getName() + ": ");
            System.out.println(field.getType().getName());
        });

        // Check Values
        Arrays.stream(particularFields).forEach(field -> {
            System.out.print(field.getName() + ": ");
            try {
                // ! Important
                field.setAccessible(true);
                System.out.println(field.get(employee));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }

        });

        // Check Access Modifers
        Arrays.stream(particularFields).forEach(field -> {
            System.out.print(field.getName() + ": ");
            System.out.println(Modifier.toString(field.getModifiers()));
        });

    }
}
