package JavaNIO.A_ChannelBasedIO;

import javax.xml.xpath.XPath;
import java.io.IOException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

public class ReadingFileViaChannel {
    public static final String path = "/home/sayan/IdeaProjects/MyJava/Java/JavaNIO/NIOFiles/";
    public static void main(String[] args) {
        int count;
        Path filepath = null;

        // First Obtain a path to the file
        try{
            filepath = Path.of(path + "Test.txt");
        } catch (InvalidPathException e){
            System.out.println("Error while collecting path");
        }

        // Second, Obtain a channel to the file
        try(SeekableByteChannel fChan = Files.newByteChannel(filepath)){

            // For Channel, we need a buffer
            ByteBuffer byteBuffer = ByteBuffer.allocate(8);

            do{
                // Read Buffer
                count= fChan.read(byteBuffer);

                // Stop when end of file is reached
                if(count!=-1){

                    //Rewind the buffer so that it can be read
                    byteBuffer.rewind();
                    //Read bytes from buffer and show them on screen as character
                    for (int i = 0; i < count; i++) {
                        System.out.print((char) byteBuffer.get());
                    }
                }
            } while(count!= -1);
            System.out.println();

        }catch(IOException e){
            System.out.println("Error while obtaining channel");
        }
    }
}
