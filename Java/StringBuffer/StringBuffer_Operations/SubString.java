package JavaCore.StringBuffer.StringBuffer_Operations;

public class SubString {
    public static void main(String[] args) {

        // Substring of a StringBuffer always a SubString
        StringBuffer sb = new StringBuffer("Java programming");
        String newSb = sb.substring(1);
        System.out.println(sb);
    }
}
