package JavaIO.IO.H_Writer;

import java.io.CharArrayWriter;
import java.io.IOException;

public class CharArrayWriterDemo {
    public static void main(String[] args) throws IOException {
        String src = "I am going in";
        char[] pipe= new char[src.length()];
        src.getChars(0,src.length(),pipe,0);

        CharArrayWriter charArrayWriter = new CharArrayWriter();
        charArrayWriter.write(pipe);

        String dst = charArrayWriter.toString();
        System.out.println(dst);

    }
}
