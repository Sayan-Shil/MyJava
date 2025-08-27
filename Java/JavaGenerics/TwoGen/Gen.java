package JavaCore.Generics.TwoGen;

import java.util.ArrayList;

public class Gen<T,V> {
    T obj;
    V obj2;

    Gen(T o1, V o2){
        obj=o1;
        obj2=o2;
    }

    T getT(){
        return obj;
    }
    V getV(){
        return obj2;
    }

    public static void main(String[] args) {
        Gen<Integer, String> gen1 = new Gen<>(15,"Sayan");
        Gen<Integer, String> gen2 = new Gen<>(16,"Arka");
        Gen<Integer, String> gen3 = new Gen<>(17,"Arpan");
        Gen<Integer, String> gen4 = new Gen<>(18,"Bibek");

        ArrayList<Gen<Integer,String>> al = new ArrayList<>();
        al.add(gen1);
        al.add(gen2);
        al.add(gen3);
        al.add(gen4);

        for (int i = 0; i < al.size(); i++) {
            if(al.get(i).getT()%2==0) System.out.println(al.get(i).getV());
        }
    }
}
