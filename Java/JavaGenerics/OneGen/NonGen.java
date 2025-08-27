package JavaCore.Generics.OneGen;

public class NonGen {
    Object obj;
    NonGen(Object o){
        obj = o;
    }

    Object getOb(){
        return obj;
    }
    void showType(){
        System.out.println(obj.getClass().getName());
    }
}
