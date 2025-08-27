package JavaIO.IO.G_Reader;

import java.io.CharArrayReader;
import java.io.IOException;

public class CharArrayReaderDemo {
    public static void main(String[] args) {
        String msg = """
                
                I know that It will happen,
                So I choose the path earlier !
                You checkmate ...
                
                """;

        char[] chars = new char[msg.length()];
        msg.getChars(0,msg.length(),chars,0);

        try(CharArrayReader charArrayReader = new CharArrayReader(chars)){
            int c;
            while((c=charArrayReader.read())!=-1){
                System.out.print((char)c);
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}
