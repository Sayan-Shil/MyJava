package JavaCore.LamdaExpression.Functional_Interface;


 interface MathFunction{
    double fx(int m, int n);
}

public class Functional_Interface {
    public static void main(String[] args) {
        MathFunction add = (m,n) -> m+n;
        MathFunction sub = (m,n) -> m-n;
        MathFunction mul = (m,n) -> m*n;
        MathFunction div = (m,n) -> m/n;

        // SAM: Single Abstract method

        System.out.println(add.fx(5,2));
        System.out.println(sub.fx(5,2));
        System.out.println(mul.fx(5,2));
        System.out.println(div.fx(5,2));

    }
}
