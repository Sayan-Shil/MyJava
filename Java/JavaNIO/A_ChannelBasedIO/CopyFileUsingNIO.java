package JavaNIO.A_ChannelBasedIO;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class CopyFileUsingNIO {
    public static final String path = "/home/sayan/IdeaProjects/MyJava/Java/JavaNIO/NIOFiles/";
    public static void main(String[] args) {
        Path source = null;
        Path target = null;

        try{
            source = Path.of(path +"Source.java");
            target = Path.of(path +"Target.java");
            Files.copy( source,target, StandardCopyOption.REPLACE_EXISTING);
        } catch (InvalidPathException ie){
            System.out.println("Invalid Path");
        } catch (IOException e){
            System.out.println("IO Exception");
        }


    }
}
