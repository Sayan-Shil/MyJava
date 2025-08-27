package JavaCore.LamdaExpression.SingleExpression;

public interface NumericTest {
    boolean test(int n);
}

class NumericTesting {
    public static void main(String[] args) {
        NumericTest isOdd = n -> n%2==1;
        NumericTest isNeg = n -> n<0;

        System.out.println(isOdd.test(15));
        System.out.println(isNeg.test(-15));

    }
}
