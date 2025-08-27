package JavaCore.StringBuffer.StringBuffer_Operations;

public class Insertion {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Java programming ");

        // Insertion of String (Exclusive for StringBuffer and StringBuilder)
        sb.insert(0,"My Favourite Language : ");
        System.out.println("After Insertion new sb : "+sb);

        // Insertion of Character (Exclusive for StringBuffer and StringBuilder)
        sb.insert(0,'S');
        System.out.println("After Insertion new sb : "+sb);

        // Insertion of Object (Exclusive for StringBuffer and StringBuilder)
        sb.insert(0,Boolean.valueOf(true));
        System.out.println("After Insertion new sb : "+sb);




    }
}
