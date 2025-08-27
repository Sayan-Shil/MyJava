package JavaCore.LamdaExpression.BlockExpression;

public interface NumericTest {
    int test(int n);
}

class NumericTesting {
    public static void main(String[] args) {
        NumericTest fact = n -> {
            int result  = 1;
            for (int i = 1; i <= n; i++) {
                result = i*result;
            }
            return result;
        };

        System.out.println(fact.test(5));
    }
}
