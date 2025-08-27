package JavaIO.IO.H_Writer;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {
    public static final String DIR = "/home/sayan/IdeaProjects/MyJava/Java/JavaIO/SavedFile";

    public static void main(String[] args) throws IOException {
        FileWriter fileWriter = new FileWriter(DIR +"/FileRW",true);
        String msg = "I am going in";
        char[] characters = new char[msg.length()];
        msg.getChars(0,msg.length(),characters,0);

        fileWriter.write(characters);
        fileWriter.close();

    }
}
