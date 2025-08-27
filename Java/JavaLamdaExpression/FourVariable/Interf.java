package JavaCore.LamdaExpression.FourVariable;

public interface Interf {
    void Do();
}

class Test{
    // 1. Static Variable
    static int w = 10;
    // 2. Instance Variable
    int z =10 ;


    public void call() {
        // Local Variable
        int z = 10; // Variable Shadow

        Interf in = () -> {
            // Lamda Local Variable
           // int z = 10;
            System.out.println(w++);
         //   System.out.println(x++);
         //   System.out.println(y++);
         //   System.out.println(z++);
        };
        in.Do();
    }

    public static void main(String[] args) {
        Test t= new Test();
        t.call();

    }

}

