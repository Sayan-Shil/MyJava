package JavaNIO.C_FetchingPathInformation;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.NotDirectoryException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

public class DirectoryDemo {
    public static final String path = "/home/sayan/IdeaProjects/MyJava/Java/JavaNIO/NIOFiles";

    public static void main(String[] args) {
        try(DirectoryStream<Path> directoryStream = Files.newDirectoryStream(Path.of(path))){
            System.out.println("Directory of "+ path);

            for(Path entry : directoryStream){
                BasicFileAttributes attributes = Files.readAttributes(entry,BasicFileAttributes.class);
                if(attributes.isDirectory()) System.out.print("<DIR> "); else System.out.print("        ");
                System.out.println(entry.getName(7));
            }

        }catch (IOException e){
            System.out.println("IO Exception");
        }
    }
}
