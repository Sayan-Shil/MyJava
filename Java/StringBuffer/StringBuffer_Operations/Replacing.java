package JavaCore.StringBuffer.StringBuffer_Operations;

public class Replacing {
    public static void main(String[] args) {

        //Replacing a set of sequence
        StringBuffer sb = new StringBuffer("Java Pvgfamming");
        System.out.println("Before Replacement : " +sb);

        sb.replace(5,9,"Prog");
        System.out.println("After Replacement : "+sb);
    }
}
