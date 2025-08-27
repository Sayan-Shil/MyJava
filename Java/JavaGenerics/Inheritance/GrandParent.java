package JavaCore.Generics.Inheritance;

import java.util.ArrayList;
import java.util.List;

public class GrandParent {

}

class Parent<T> extends GrandParent {

}

class child<T> extends Parent<T>{
    public static void main(String[] args) {
        var con = new ArrayList<>(List.of(1,2,3,4,1.1,"Sayan"));
        con.add("Sayan");
        System.out.println(con);
    }
}
