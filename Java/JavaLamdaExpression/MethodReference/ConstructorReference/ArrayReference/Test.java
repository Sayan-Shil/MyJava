package JavaCore.LamdaExpression.MethodReference.ConstructorReference.ArrayReference;


import java.util.List;

interface Supplier<T> {
    T supply(int size);
}
public class Test {
    public static void main(String[] args) {
        Supplier<String[]> spl = String[]::new;
        Supplier<int[]> splint = int[]::new;
        String[] s = spl.supply(4);
        int[] i = splint.supply(5);

    }
}
