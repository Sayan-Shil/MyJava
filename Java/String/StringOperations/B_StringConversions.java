package JavaCore.String.StringOperations;

public class B_StringConversions {
    public static void main(String[] args) {
        // String Conversion with toString() :

        // Any Object or Primitive to String via : String.valueOf() static method
        // In Object, String.valueOf() calls String toString() method of the respective class
        // For Personal Class, overriding toString() is good practise

        class Pen{
            int price;
            String company;

            @Override
            public String toString(){
                return company + " ka " + price + " wala Pen";
            }
        }

        Pen p = new Pen();
        p.price = 120;
        p.company = "Celio";
        System.out.println(p);




    }
}
