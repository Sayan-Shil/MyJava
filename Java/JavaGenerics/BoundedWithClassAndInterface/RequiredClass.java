package JavaCore.Generics.BoundedWithClassAndInterface;

import java.io.Serializable;

public class RequiredClass<T extends SuperClass & Serializable> {
    public static void main(String[] args) {

        // RequiredClass<ClassWithSuperClass> obj = new RequiredClass<ClassWithSuperClass>();
        RequiredClass<ClassWithSuperClassAndInterface> obj1 = new RequiredClass<ClassWithSuperClassAndInterface>();

    }
}
