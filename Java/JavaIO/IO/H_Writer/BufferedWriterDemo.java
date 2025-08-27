package JavaIO.IO.H_Writer;

import java.io.BufferedWriter;
import java.io.CharArrayWriter;
import java.io.IOException;

public class BufferedWriterDemo {
    public static void main(String[] args) throws IOException {

        String s  = "I am going";
        String des;

        char[] ch = new char[s.length()];
        s.getChars(0,s.length(),ch,0);

        CharArrayWriter charArrayWriter = new CharArrayWriter();
        BufferedWriter bufferedWriter = new BufferedWriter(charArrayWriter);

        bufferedWriter.write(ch);
        bufferedWriter.flush();

        des = charArrayWriter.toString();
        System.out.println(des);

    }
}
