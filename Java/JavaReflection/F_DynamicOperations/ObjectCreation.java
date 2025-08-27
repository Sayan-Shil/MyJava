package JavaReflection.F_DynamicOperations;


import JavaReflection.Z.Employee;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ObjectCreation {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {

        // Create Via Constructor
        Class c  = Employee.class;
        Constructor<?> conn = c.getConstructor();
        Object o = conn.newInstance();
        Employee employee = (Employee) o;
        System.out.println(employee);

        Constructor<?> conn2 = c.getConstructor(String.class,int.class,double.class);
        Object o2 = conn2.newInstance("sayan",45,60);
        Employee employee2 = (Employee) o2;
        System.out.println(employee2);

    }
}
