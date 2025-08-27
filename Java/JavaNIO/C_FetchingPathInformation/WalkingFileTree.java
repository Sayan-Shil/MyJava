package JavaNIO.C_FetchingPathInformation;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

class MyFileVisitor extends SimpleFileVisitor<Path>{

    @Override
    public FileVisitResult visitFile(Path path, BasicFileAttributes attrs) throws IOException {
        System.out.println(path.getName(7));
        return FileVisitResult.CONTINUE;
    }
    @Override
    public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
        System.out.println("Dir: " + dir);
        return FileVisitResult.CONTINUE;
    }
}

public class WalkingFileTree {
    public static final String path = "/home/sayan/IdeaProjects/MyJava/Java/JavaNIO";
    public static void main(String[] args) {
        try{
            Files.walkFileTree(Path.of(path),new MyFileVisitor());
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
