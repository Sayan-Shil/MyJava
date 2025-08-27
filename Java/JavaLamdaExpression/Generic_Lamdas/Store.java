package JavaCore.LamdaExpression.Generic_Lamdas;

import java.util.List;

public interface Store<T> {
    List<T> store(T... args);
}


class SayType {
    public static void checkStore(List<?> list){
        System.out.println(list);
    }
    public static void main(String[] args) {
        Store<Integer> intContainer  = (m) -> List.of(m);
        Store<String> stringContainer  = (m) -> List.of(m);
        checkStore(intContainer.store(new Integer[]{1,2,3,4,5,6}));
        checkStore(stringContainer.store(new String[]{"Sayan","Arka","Arpan"}));
    }
}
