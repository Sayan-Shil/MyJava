package JavaIO.IO.G_Reader;

import java.io.*;

public class BufferedReaderDemo {
    public static final String DIR = "/home/sayan/IdeaProjects/MyJava/Java/JavaIO/SavedFile";

    public static void main(String[] args) {
        File file = new File(DIR + "/Path.txt");
        try(FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader)){
            int c;
            while((c=bufferedReader.read())!= -1){
                System.out.print((char)c);
            }

        } catch (IOException ie){
            System.out.println("IO Exception");
        }
    }
}
