package JavaNIO.B_StreamBasedIO;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class BasicReadingInStream
{
    public static final String path = "/home/sayan/IdeaProjects/MyJava/Java/JavaNIO/NIOFiles/";

    public static void main(String[] args) {
        try(InputStream inputStream = new BufferedInputStream(Files.newInputStream(Path.of(path + "StreamWrite.txt")))){
            int count;
            while((count=inputStream.read()) != -1){
                System.out.print((char) count);
            }
            System.out.println();
        } catch (IOException e){
            System.out.println("IOException");
        }
    }
}
