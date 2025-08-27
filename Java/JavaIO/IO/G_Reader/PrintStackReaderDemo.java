package JavaIO.IO.G_Reader;

import java.io.CharArrayReader;
import java.io.IOException;
import java.io.PushbackReader;
import java.util.Arrays;

public class PrintStackReaderDemo {
    public static void main(String[] args) throws IOException {
        String s = "ABCDEFGH";
        char[] chars = new char[s.length()];
        s.getChars(0,s.length(),chars, 0);
        CharArrayReader arrayReader = new CharArrayReader(chars);

        PushbackReader pushbackReader = new PushbackReader(arrayReader, 4);
        int i = pushbackReader.read();
        System.out.println((char)i);
        char[] ch = new char[4];
        pushbackReader.read(ch);
        System.out.println(Arrays.toString(ch));
        pushbackReader.unread(ch);
        System.out.println((char)pushbackReader.read());


    }
}
