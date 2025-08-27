package JavaNIO.A_ChannelBasedIO;

import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class EnhancedWritingFileViaChannel {
    public static final String path = "/home/sayan/IdeaProjects/MyJava/Java/JavaNIO/NIOFiles/";
    public static void main(String[] args) {
        int count;
        Path filepath = null;

        try{
            filepath = Path.of(path+ "EnhanceWrite.txt");
        } catch (InvalidPathException ip){
            System.out.println("Path Not Available");
        }


        try(FileChannel fileChannel = (FileChannel) Files.newByteChannel(filepath ,StandardOpenOption.READ,StandardOpenOption.WRITE,StandardOpenOption.CREATE)){

//            ByteBuffer buffer = ByteBuffer.allocate(26);
//            for (int i = 0; i < 26; i++) {
//                buffer.put((byte) ('A' +i));
//            }
//            buffer.rewind();
//
//            fileChannel.write(buffer);

            MappedByteBuffer byteBuffer = fileChannel.map(FileChannel.MapMode.READ_WRITE,0,26);
            for (int i = 0; i < 26; i++) {
                byteBuffer.put((byte) ('A' + i));
            }

        } catch (Exception e){
            System.out.println("IO Exception");
        }
    }

}
