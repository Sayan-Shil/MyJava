package JavaIO.IO.E_InputStream;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandomAccessFileDemo {
    public static final String DIR = "/home/sayan/IdeaProjects/MyJava/Java/JavaIO/SavedFile";

    public static void main(String[] args) throws IOException {
        File file = new File(DIR + "/RandomFile");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file,"rw");
        // Write Operation
        randomAccessFile.writeUTF("Java");
        randomAccessFile.writeDouble(89.56);

        // Reset pointer for reading
        randomAccessFile.seek(0);

        // Read Operation in the same order
        String s = randomAccessFile.readUTF();
        double d = randomAccessFile.readDouble();

        System.out.println("String read: " + s);
        System.out.println("Double read: " + d);
    }
}
