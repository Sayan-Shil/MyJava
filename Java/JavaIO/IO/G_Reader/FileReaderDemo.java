package JavaIO.IO.G_Reader;

import java.io.FileReader;
import java.io.IOException;

public class FileReaderDemo {
    public static final String DIR = "/home/sayan/IdeaProjects/MyJava/Java/JavaIO/SavedFile";

    public static void main(String[] args) throws IOException {
        FileReader fileReader = new FileReader(DIR +"/FileRW");
        int c;
      while((c= fileReader.read())!= -1){
          System.out.print((char)c);
      }

    }
}
