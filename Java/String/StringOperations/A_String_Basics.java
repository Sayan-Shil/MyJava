package JavaCore.String.StringOperations;

public class A_String_Basics {
    public static void main(String[] args) {
        //  String Literals are another way to create an object
        String s1 = "Sayan Shil";
        String s2 = new String("Sayan Shil");
        System.out.println("String by Literals : " +s1);
        System.out.println("String by new operator : " +s2);

        System.out.println("Length of String made by Literals " + "Sayan Shil".length());
        System.out.println("Length of String made by new operator " + new String("Sayan Shil").length());

        // String Concatenation :
        String s3 = "Hello ";
        String s4 ="Java!!";
        String s5 = s3 + s4;
        System.out.println("Concatenate by  + operator : " +s5);
        // s3 + s4 !! Right but will not change anything, a garbage value (Immutability Property)
        // String s5 = s3 * s4; !Error
        // String s5 = s3 - s4; !Error
        // String s5 = s3 / s4; !Error
        // String s5 = s3 % s4; !Error

        String s6 = new String("Welcome");
        String s7 =  s6 + "To My YouTube Channel !!" ;
        System.out.println(" Concatenate with + A Literal and a Object : " +s7);

        //String concatenation with another data type

        // Int: Java evaluates expressions from left to right, and as soon as it finds a String,
        // the rest of the + operations turn into String concatenation.

        int num1 = 69;
        int num2 = 33;
        String s8 = "Java";
        String s9 = "Script";

        System.out.println("Java Concatenation with int -------------");
        System.out.println(num1+num2+s8+s9);
        System.out.println(num1+s8+num2+s9);
        System.out.println(s8+num1+num2+s9);
        System.out.println(s8+s9+num1+num2);
        System.out.println(s8+s9+(num1+num2)); // Parenthesis preference higher
        System.out.println("-----------------------------------");

        // boolean:
        boolean flag1 = true;
        boolean flag2 = false;
        String s10 = "Java";
        System.out.println("Java Concatenation with boolean -------------");
        System.out.println(flag1+s10+flag2);
        System.out.println("-------------------------------------------");



    }
}
