package JavaCore.StringBuffer.StringBuffer_Constructors;

public class SbConst {
    public static void main(String[] args) {

        // Default Constructor
        StringBuffer sb = new StringBuffer();
        System.out.println(sb); // Reserves rooms for 16 Characters without Re allocation

        // Constructor With Capacity Parameter
        StringBuffer sb2 = new StringBuffer(20);
        System.out.println("Default Capacity : " +sb.capacity());
        System.out.println("Custom Capacity : " +sb2.capacity());

        //Constructor with initialization String Literal
        StringBuffer sb3 = new StringBuffer("Java StringBuffer");
        System.out.println("Constructor with String literals : " +sb3);

        //Constructor with CharSequence
        CharSequence cs = "Java StringBuffer";
        StringBuffer sb4 = new StringBuffer(cs);
        System.out.println("Constructor with CharSequence : " +sb4);

    }
}
