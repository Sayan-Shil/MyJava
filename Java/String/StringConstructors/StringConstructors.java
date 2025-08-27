package JavaCore.String.StringConstructors;

public class StringConstructors {

    public static void main(String[] args) {
        // Default Constructor
        String s1 = new String();
        System.out.println("Default Constructor : " +s1);

        // Constructor with char array parameter
        String s2 = new String(new char[]{'J','A','V','A'});
        System.out.println("String with Char Array Argument : " +s2);

        // Constructor with char array parameter with starting index and length
        String s3 = new String(new char[]{'J','A','K','A','R','T','A'}, 2,3);
        System.out.println("String with Char Array Argument with starting index And length : " +s3);

        // Constructor with a String object
        String s4 =  new String(s2);
        System.out.println("String with String object parameter : " +s4);

        // Constructor with String Literal (A String Object)
        String s5 =  new String("Java Guy");
        System.out.println("String with String Literal : " +s5);

        // Constructor with Byte Array Parameter for 8-Bit ASCII Support instead of 16-bit Unicode Char on the Internet
        String s6 = new String(new byte[]{74,65,86,65});
        System.out.println("String with Byte Array Argument : " +s6);

        //Constructor with Byte Array Parameter with starting index and length
        String s7 = new String(new byte[]{74,65,86,65}, 1,2);
        System.out.println("String with Byte Array Argument with starting index And length : " +s7);

        // Constructor with int Array Parameter for 16-bit Unicode on the Internet (Here offset and length must)
        String s8 = new String(new int[]{74,65,86,65},1,2);
        System.out.println("String with Unicode int[] param : " +s8);

        //Constructor with StringBuffer Parameter
        StringBuffer sb = new StringBuffer("Java");
        String s9 =  new String(sb);
        System.out.println("String with StringBuffer parameter : " +s9);

        //Constructor with StringBuilder Parameter
        StringBuilder sbd = new StringBuilder("Java");
        String s10 =  new String(sbd);
        System.out.println("String with StringBuilder parameter : " +s10);

    }
}
