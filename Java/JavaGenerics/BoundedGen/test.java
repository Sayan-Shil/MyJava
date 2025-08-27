package JavaCore.Generics.BoundedGen;

public class test {
    public static void main(String[] args) {
        Number[] n = {1,2,3,5,4,5.5,2.25,1.2f};
        String[] s = {"2","1","3"};

        BGen1<Number> bgen1 = new BGen1<>(n);
        bgen1.getAverage();
       // BGen1<String> bgen1 = new BGen1<>(s);
       // bgen1.getAverage();
        BGen2<Number> bgen2 = new BGen2<>(n);
       // bgen2.getAverage();
       // BGen2<String> bgen2 = new BGen2<>(s);
       // bgen2.getAverage();
    }
}
