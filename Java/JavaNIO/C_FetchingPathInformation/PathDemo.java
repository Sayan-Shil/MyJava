package JavaNIO.C_FetchingPathInformation;

import javax.swing.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

public class PathDemo {
    public static final String path = "/home/sayan/IdeaProjects/MyJava/Java/JavaNIO/NIOFiles/";
    public static void main(String[] args) {
        Path filepath = Path.of(path +"Source.java");

        System.out.println("File name : " +filepath.getName(7));
        System.out.println("Path: " +filepath);
        System.out.println("Absolute Path: " +filepath.toAbsolutePath());
        System.out.println("Parent: "+filepath.getParent());

        System.out.println(Files.exists(filepath) ? "File Exist" : "File Not Exist");
        System.out.println(Files.isReadable(filepath) ? "Yes,Readable" : "No, Not Readable");

        try{
            BasicFileAttributes attributes = Files.readAttributes(filepath,BasicFileAttributes.class);

            if(attributes.isDirectory()) System.out.println("Yes, It is Directory"); else System.out.println("Not an Directory");
            if(attributes.isRegularFile()) System.out.println("Yes, It is Regular File"); else System.out.println("Not an Regular File");
            if(attributes.isSymbolicLink()) System.out.println("Yes, It is Symbolic Link"); else System.out.println("Not an Symbolic Link");
            System.out.println("Last Modified "+ attributes.lastAccessTime() );
            System.out.println("Size "+attributes.size() + "Bytes");

        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
