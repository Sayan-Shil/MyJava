package JavaCore.Generics.OneGen;

public class Gen<T> {
    T obj;                 // Parameterized Type
    Gen(T ob){        // parameterized Constructor
        obj=ob;
    }

    T getOb(){             // Parameterized Method
        return obj;
    }

    void showType(){
        System.out.println(obj.getClass().getName());
    }
}
