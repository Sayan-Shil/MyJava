package JavaIO.IO.H_Writer;

import java.io.CharArrayWriter;
import java.io.PrintWriter;

public class PrintWriterDemo {

    public static void main(String[] args) {
        String s  = "I am going";
        String des;

        char[] ch = new char[s.length()];
        s.getChars(0,s.length(),ch,0);

        CharArrayWriter charArrayWriter = new CharArrayWriter();
        PrintWriter printWriter = new PrintWriter(charArrayWriter);

        printWriter.println("Hello World");
        printWriter.println(ch);

         des = charArrayWriter.toString();
        System.out.println(des);
    }
}
