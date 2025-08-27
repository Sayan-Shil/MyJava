package JavaCore.String.StringOperations;

public class E_String_Searching {
    public static void main(String[] args) {

        // Comparison means returning boolean
        // Searching means returning a value (index in this case)



        String s ="Honululu";
        // First Occurrence of char via Index
        System.out.println("First occurrence of u in Honulunu is : " +s.indexOf('u'));
        // Last Occurrence of char via Index
        System.out.println("Last occurrence of u in Honulunu is : " +s.lastIndexOf('u'));
        // First Occurrence of substring via Index
        System.out.println("First occurrence of ulu in Honulunu is : " +s.indexOf("ulu"));
        // Last Occurrence of substring via Index
        System.out.println("Last occurrence of ulu in Honulunu is : " +s.lastIndexOf("ulu"));

        // First Occurrence of u but new startIndex
        System.out.println("First occurrence of u in Honulunu is after 4 : " +s.indexOf('u',4));
        // First Occurrence of u but new endIndex
        System.out.println("Last occurrence of u in Honulunu is before 6 : " +s.lastIndexOf('u',6));



    }
}
