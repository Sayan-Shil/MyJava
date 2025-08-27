package JavaCore.String.StringOperations;

import java.util.Arrays;

public class C_Character_Extraction {
    public static void main(String[] args) {

        String s = "I Love Java";
        // Extract an individual character via Indexing :
        char c = s.charAt(2);
        System.out.println("Extracting Character via charAt() : " +c);

        //extracting Multiple Character via getChat Method inside a char Array
        String s2 = "ABCJAVAEFGH" ; // Here java is trapped, after 2nd Index and before 7 Index, So the Index is 3 to (6+1) = 3 to 7
        int startIndex  = 3;
        int lastIndex = 7;
        char[] container = new char[lastIndex-startIndex];
        int containerIndex = 0;
        System.out.println("Before Filling : " + String.valueOf(container));
        s2.getChars(startIndex,lastIndex,container,containerIndex);
        System.out.println("After Filling : " + String.valueOf(container));

        // Extracting Byte values in case of ASCII
        String s3 = "Java";
        byte[] byteArray = s3.getBytes();
        System.out.println(Arrays.toString(byteArray));

        // Extracting Characters in Character Array for DSA Array Manipulation
        String s4 = "Java";
        char[] ch = s4.toCharArray();
        System.out.println(Arrays.toString(ch));



    }
}
