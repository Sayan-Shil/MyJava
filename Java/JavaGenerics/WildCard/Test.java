package JavaCore.Generics.WildCard;

import java.util.List;

public class Test {
    public static void main(String[] args) {
        Integer[] list1 = {1,2,3,4,5,6};
        Double[] list2 = {1.1,2.2,3.3,4.4,5.5,6.6};

        State<Integer> s1 = new State<>(list1);
        State<Double> s2 = new State<>(list2);

       // System.out.println(s1.isSameAverageWithoutWild(s2));
        System.out.println(s1.isSameAverageWithWild(s2));
    }
}
