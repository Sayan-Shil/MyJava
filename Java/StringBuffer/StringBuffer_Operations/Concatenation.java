package JavaCore.StringBuffer.StringBuffer_Operations;

public class Concatenation {
    public static void main(String[] args) {

        // String Concatenation with append() :
        StringBuffer sb = new StringBuffer("Java ");
        sb.append("Language ");
        System.out.println("New sb : " +sb);

        // Integer Concatenation with append() :
        sb.append(2004);
        sb.append(" ");
        System.out.println("New sb : " +sb);

        //Object Concatenation with append()
        sb.append(Double.valueOf(25.46));
        System.out.println("New sb : " +sb);


    }
}
