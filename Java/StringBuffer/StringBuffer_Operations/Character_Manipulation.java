package JavaCore.StringBuffer.StringBuffer_Operations;

import java.util.Arrays;

public class Character_Manipulation {
    public static void main(String[] args) {
        // Same like String, StringBuffer has charAt() method for Character Extraction
        // Along with that, also as StringBuffer is mutable, so extra method called- "setChatAt() is there

        StringBuffer sb = new StringBuffer("Java Panguage");
        System.out.println("Character at 5th Position : " +sb.charAt(5));
        // Character Insertion
        System.out.println("Before Modification : " +sb);
        sb.setCharAt(5,'L');
        System.out.println("After Modification : " +sb);

        // Extracting Character Array
        int startIndex = 3;
        int endIndex = 8;
        char[] c = new char[endIndex-startIndex];
        System.out.println("Initially Character Array : " + Arrays.toString(c));
        int targetStart = 0;
        sb.getChars(startIndex,endIndex,c,targetStart);
        System.out.println("Finally Character Array : " + Arrays.toString(c));

    }
}
