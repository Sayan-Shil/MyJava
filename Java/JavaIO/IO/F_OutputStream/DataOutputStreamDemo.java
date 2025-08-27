package JavaIO.IO.F_OutputStream;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class DataOutputStreamDemo {
    public static final String DIR = "/home/sayan/IdeaProjects/MyJava/Java/JavaIO/SavedFile";
    public static void main(String[] args) throws IOException {

        FileOutputStream fileOutputStream = new FileOutputStream(DIR + "/COPYRIGHT");
        try(DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream)){
            dataOutputStream.writeInt(4560);
            dataOutputStream.writeDouble(65.69);
            dataOutputStream.writeBoolean(true);
            dataOutputStream.writeChars("Java");
        }


    }
}
