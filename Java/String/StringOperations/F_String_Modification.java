package JavaCore.String.StringOperations;

public class F_String_Modification {
    public static void main(String[] args) {
        // Whenever there is a modification in a string, the instance cannot be modified; if modified new instance
        // copy of the previous one is used. If any reference variable catches, fine ! otherwise garbage.

        // SubString

        //Substring at startIndex
        String s = "SAYAN";
        s.substring(1); // No changes
        System.out.println("Before Reassignment : " +s);
        s = s.substring(1);
        System.out.println("After Reassignment : " +s);
        s= "SAYAN";
        //Substring at startIndex ends before endIndex
        s.substring(1,4); // No changes
        System.out.println("Before Reassignment : " +s);
        s = s.substring(1,4);
        System.out.println("After Reassignment : " +s);
        System.out.println("\n\n");


        //Concatenation

        // Concatenation with Concat() Method
        String name = "Sayan ";
        String name2 = name + "Shil";
        String name3 = name.concat("Shil");
        System.out.println("Concat with + : " +name2);
        System.out.println("Concat with concat() : " +name3);

        int x = 9;
        String x2 = "Java";
        System.out.println(x+x2);
       // System.out.println(x2.concat(x)); //Error , Only String can be passed


        // Concatenation with static join() used to join with delimiter
        String n1 = "Sayan";
        String n2 = "Arka";
        String n3 = "Aditya";
        String n4 = "Pritam";

        String bgmiSquad = String.join("😊 ", n1,n2,n3,n4);
        System.out.println(bgmiSquad);
        System.out.println("\n\n");


        //Changing Case
        String X = "abcdefghijklmnopqrst";
        String upper = X.toUpperCase();
        System.out.println("UpperCase : " +upper);
        String lower = upper.toLowerCase();
        System.out.println("Lowercase : " +lower);

        //Replacing

        //Replace it with character
        String sentence = "I love pava, pava is my favourite language";
        String correctSentence = sentence.replace('p','J');
        System.out.println(correctSentence);
        String arkasentence = correctSentence.replace("Java", "Python");
        arkasentence = arkasentence.replace("I", "Arka");
        arkasentence = arkasentence.replace("love", "loves");
        arkasentence = arkasentence.replace("my", "his");
        System.out.println(arkasentence);
        System.out.println("\n\n");

        // trimming

        //trim() - deletes all characters with ASCII 32 or less than 32
        // 32 = space, \t
        String str = "                 abc";
        System.out.println("Before Trimming : " +str);
        System.out.println("After Trimming : " +str.trim());
        str = "\t\t\t\t\t\t\tabc";
        System.out.println("Before Trimming : " +str);
        System.out.println("After Trimming : " +str.trim());
        str = "\n\n\n\n\nabc";
        System.out.println("Before Trimming : " +str);
        System.out.println("After Trimming : " +str.trim());


        //strip() are Unicode version of trim (JDK11)
        String str2 = "\u2005Hello\u2005\u2005"; // \u2005 is a Unicode whitespace

        System.out.println("Before Trimming :" +str2);

        System.out.println(str2.trim().length());  // Output: 8 (whitespace remains) (3 Unicode + 5 characters)
        System.out.println(str2.strip().length()); // Output: 5 (whitespace removed) (5 characters)
        System.out.println(str2.stripLeading().length()); // Output: 7 (Leading whitespace removed) (2 Unicode + 5 characters)
        System.out.println(str2.stripTrailing().length()); // Output: 6 (Leading whitespace removed) (1 Unicode + 5 characters)

        // stripIndent() in JDK15 for text blocks mostly
        String html = """
        [{
            "name": "Sayan",
            "lang": "Java"
        }]
        """;

        System.out.println("Before stripIndent():");
        System.out.println("[" + html + "]");

        String cleaned = html.stripIndent();

        System.out.println("After stripIndent():");
        System.out.println("[" + cleaned + "]");
        System.out.println("\n\n");

        //Replace Escape Sequence with own character
        String input = "Unicode letter: \\u0041, New Line: \\n, Tab: \\t";
        String result = input.translateEscapes();

        System.out.println("Before: " + input);
        System.out.println("After : " + result);











    }
}
