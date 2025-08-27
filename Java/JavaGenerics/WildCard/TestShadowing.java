package JavaCore.Generics.WildCard;

public class TestShadowing {

   static void call(child c){
       System.out.println("Called on "+ c.x);
   }

    static <T extends Parent> void parameterizedCall(T c){
        System.out.println("Called on "+c.x);
    }


    public static void main(String[] args) {
        child c = new child();
        call(c);
        parameterizedCall(c);

    }

}

class Parent{
    int x =15;
}
class child extends Parent {
    int x =10;
}
