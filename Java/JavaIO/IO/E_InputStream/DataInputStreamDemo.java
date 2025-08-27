package JavaIO.IO.E_InputStream;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class DataInputStreamDemo {
    public static final String DIR = "/home/sayan/IdeaProjects/MyJava/Java/JavaIO/SavedFile";
    public static void main(String[] args) throws IOException {

        FileInputStream fileInputStream = new FileInputStream(DIR+ "/COPYRIGHT");
        try(DataInputStream dataInputStream=new DataInputStream(fileInputStream)){
            // Skip previous binary data if any
            int i = dataInputStream.readInt();       // skip int
            double d = dataInputStream.readDouble();    // skip double
            boolean b = dataInputStream.readBoolean();   // skip boolean

            // Read 4 chars for "Java"
            StringBuilder sb = new StringBuilder();
            for(int j = 0; j < 4; j++) {
                sb.append(dataInputStream.readChar());
            }

            System.out.println("Chars: " + sb.toString());  // Output: Java
            System.out.println(i);
            System.out.println(d);
            System.out.println(b);
        }

    }
}
