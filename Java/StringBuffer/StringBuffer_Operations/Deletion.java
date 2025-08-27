package JavaCore.StringBuffer.StringBuffer_Operations;

public class Deletion {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Javacp");
        System.out.println("Original sb : " +sb);

        //Deletion in StringBuffer always index based
        sb.delete(4,5);
        System.out.println("After Deletion sb : "+sb);

        // Deletion of character also always indexes based
        sb.deleteCharAt(4);
        System.out.println("After Deletion sb : "+sb);


        //Reverse
        sb.reverse();
        System.out.println("Reversed sb : " +sb);


    }
}
