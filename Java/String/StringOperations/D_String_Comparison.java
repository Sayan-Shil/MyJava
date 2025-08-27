package JavaCore.String.StringOperations;

public class D_String_Comparison {
    public static void main(String[] args) {

 // String literals are stored in the String Pool (part of the heap).
// When a String is created using the `new` keyword, a new object is always created in the heap,
// even if the same literal exists in the pool.
// When a String is created using a literal (e.g., String s = "hello";),
// the JVM checks the String Pool first:
// - If the literal already exists, it reuses the reference from the pool.
// - If not, it adds the new literal to the pool and returns its reference.

        // Reference-Dependent Comparison: '=='
        // Content-Dependent Comparison: equals(), equalsIgnoreCase() [ Overridden in String ]

        String s1 = new String("Java");
        String s2 = new String("Java");
        String s3 = "Java";
        String s4 = "Java";

        System.out.println("""
                
                       Heap            String Constant Pool
                       
                       s1                      "Java" ---> s3
                       s2                        |
                                                  ------> s4
                
                """);

        // Reference-Dependent '=='
        System.out.println("Reference-Dependent with '==' : ");
        System.out.println(s1==s2); // False
        System.out.println(s1==s3); //False
        System.out.println(s1==s4); //False
        System.out.println(s3==s4); //True
        System.out.println(s3==s2);  //False

        //Content-dependent 'equals();
        System.out.println("Content-Dependent with 'equals()' : ");
        System.out.println(s1.equals(s2)); // True
        System.out.println(s1.equals(s3)); //True
        System.out.println(s1.equals(s4)); // True
        System.out.println(s3.equals(s4)); //True
        System.out.println(s3.equals(s2));  //True

        System.out.println("Content-Dependent with 'equals()' : ");
        String s5 = "JAVA";
        System.out.println(s3.equals(s5));

        // Ignore Case with ' equalsIgnoreCase() '
        System.out.println("Content-Dependent with 'equalsIgnoreCase()' : ");
        System.out.println(s3.equalsIgnoreCase(s5));
        System.out.println("\n\n");


        //Comparison of ranges between Strings with regionMatches()
        String s6 = "01234JAVA9101112";
        int s6StratIndex = 5;
        String s7 = "0JAVA6789101112";
        int s7StratIndex = 1;
        String s8 = "012345678Java";
        int s8StratIndex = 9;

        boolean isS6AndS7Same = s6.regionMatches(5,s7,1,4);
        System.out.println("Is S6 ans S7 Same? " +isS6AndS7Same);

        boolean isS7AndS8Same = s7.regionMatches(1,s8,9,4);
        System.out.println("Is S6 ans S7 Same? " +isS7AndS8Same ); //

        boolean isS6AndS7AndS8Same = s6.regionMatches(5,s7,1,4) && s7.regionMatches(1,s8,9,4);
        System.out.println("Is S6 ans S7 and S8 Same? " +isS6AndS7AndS8Same);

        boolean isS6AndS7AndS8SameWithFlag = s6.regionMatches(true,5,s7,1,4) && s7.regionMatches(true,1,s8,9,4);
        System.out.println("Is S6 ans S7 and S8 Same? " +isS6AndS7AndS8SameWithFlag);
        System.out.println("\n\n");



        // Checking the prefix or suffix
        String name1 = "Mr. XYZ Henry";
        String name2 = "Miss. MN Driscoll";

        System.out.println("Is name 1 starts with \"Mr.\" --> " + name1.startsWith("Mr."));
        System.out.println("Is name 2 starts with \"Mr.\" --> " + name2.startsWith("Mr."));

        System.out.println("Is name 1 ends with \"Driscoll\" ? --> " +name1.endsWith("Driscoll"));
        System.out.println("Is name 2 ends with \"Driscoll\" ? --> " +name2.endsWith("Driscoll"));

        System.out.println(" Is in 5th Prefix is XYZ in name 1? --> " +name1.startsWith("XYZ",4));
        System.out.println(" Is in 5th Prefix is XYZ in name 2? --> " +name2.startsWith("XYZ",4));
        System.out.println("\n\n");

        // Comparison with  CompareTo() of Comparable<T>
        // -ve: invoking string less than passed string
        // +ve: invoking string greater than passed string
        // 0: invoking string same as passed string

        // In Natural Order Sorting, Strings are stored based on ASCII value of char from lets to right. If matches then
        // next string

        String invoking = "ABC";
        String pass = "abc";
        determineWithCompareTo(invoking,pass);

        invoking = "ABC";;
        pass = "ABCD";
        determineWithCompareTo(invoking,pass);

        invoking = "ABCDEFGHIKLMNOPQRSTUVWZ";;
        pass = "abc";
        determineWithCompareTo(invoking,pass);

        invoking = "abc";;
        pass = "abc";
        determineWithCompareTo(invoking,pass);

        invoking = "abd";;
        pass = "abc";
        determineWithCompareTo(invoking,pass);

        invoking = "abc";;
        pass = "1abc";
        determineWithCompareTo(invoking,pass);

        invoking = ";";;
        pass = ",";
        determineWithCompareTo(invoking,pass);



    }

    public static void determineWithCompareTo(String invoking , String pass ){
        int res  = invoking.compareTo(pass);
        if(res>0){
            System.out.println(invoking +" dominates "+pass);
        }
        else if(res<0){
            System.out.println(pass +" dominates "+invoking);
        }
        else {
            System.out.println(invoking + " & " +pass + " : Both are Same !");
        }
    }
}
