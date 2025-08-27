package JavaNIO.B_StreamBasedIO;


import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class BasicWritingInStream {
    public static final String path = "/home/sayan/IdeaProjects/MyJava/Java/JavaNIO/NIOFiles/";

    public static void main(String[] args) {
        try(OutputStream outputStream = new BufferedOutputStream(Files.newOutputStream(Path.of(path + "StreamWrite.txt")))){

            String src = "I am going in";
            outputStream.write(src.getBytes());
            outputStream.flush();

        } catch (IOException e){
            System.out.println("IO Exception caught");
        }
    }
}
