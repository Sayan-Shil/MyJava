package JavaReflection.D_Methods;

import JavaReflection.Z.Employee;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class Methods {

    public static void main(String[] args) {
        Employee employee = new Employee("Sayan Shil",61,45000);
        Class c = employee.getClass();

        Method[] methods = c.getDeclaredMethods();

        // Get Method Names
        Arrays.stream(methods).forEach(method -> System.out.println(method.getName()));

        // Check Modifiers
        Arrays.stream(methods).forEach(method -> {
            System.out.print(method.getName()+ ": ");
            System.out.println(Modifier.toString(method.getModifiers()));
        });

        // Check parameterized Methods
        Arrays.stream(methods).forEach(method -> {
            System.out.print(method.getName()+ ": ");
            Class[] classes = method.getParameterTypes();
            if(classes ==null | classes.length==0){
                System.out.println("NO Parameter");
            } else {
                Arrays.stream(classes).forEach(ch -> System.out.print(ch.getName()+" "));
                System.out.println();
            }
        });

        // Check Exceptions Methods
        Arrays.stream(methods).forEach(method -> {
            System.out.print(method.getName()+ ": ");
            Class[] classes = method.getExceptionTypes();
            if(classes.length == 0){
                System.out.println("NO Exception");
            } else {
                Arrays.stream(classes).forEach(ch -> System.out.print(ch.getName()+" "));
                System.out.println();
            }
        });



    }
}
