package JavaNIO.A_ChannelBasedIO;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

public class EnhancedReadingFileViaChannel {
    public static final String path = "/home/sayan/IdeaProjects/MyJava/Java/JavaNIO/NIOFiles/";
    public static void main(String[] args) {
        try(FileChannel fileChannel = (FileChannel) Files.newByteChannel(Path.of(path+"Test.txt"))){

            long fSize = fileChannel.size();

            MappedByteBuffer mappedByteBuffer = fileChannel.map(FileChannel.MapMode.READ_ONLY,0,fSize);

            for (int i = 0; i < fSize; i++) {
                System.out.print((char) mappedByteBuffer.get());
            }
            System.out.println();

        }catch (InvalidPathException | IOException e){
            System.out.println("Something error!");
        }
    }
}
