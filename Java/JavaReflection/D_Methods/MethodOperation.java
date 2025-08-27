package JavaReflection.D_Methods;

import JavaReflection.Z.Employee;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public class MethodOperation {
    public static void nextLine(){
        System.out.println();
        System.out.println();
    }
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Employee employee = new Employee("Sayan Shil",61,45000);
        Class c = employee.getClass();

        Method[] methods = c.getDeclaredMethods();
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
        nextLine();
        System.out.println("-------RUNNING--------");
        Method method = c.getDeclaredMethod("calculateAnnualSalary",double.class);
        method.setAccessible(true);
        System.out.println(method.invoke(employee,50000));
        // By Static
        System.out.println(method.invoke(null,24000));


    }
}
