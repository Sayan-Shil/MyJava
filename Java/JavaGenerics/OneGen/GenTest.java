package JavaCore.Generics.OneGen;

public class GenTest {
    public static void main(String[] args) {
        Gen<Integer> gen1;
        NonGen nongen1;
        Gen<String> gen2;
        NonGen nongen2;


        gen1 = new Gen<Integer>(10);
        nongen1 = new NonGen(10);

        gen2= new Gen<>("Sayan");
        nongen2 = new NonGen("Sayan");



        gen1.showType();
        nongen1.showType();

        int x = gen1.getOb();
        int X = (Integer)nongen1.getOb();

        System.out.println(x);
        System.out.println(X);

       // gen1 = gen2;
        nongen1 = nongen2;
    }


}
