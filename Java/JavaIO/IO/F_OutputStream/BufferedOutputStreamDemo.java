package JavaIO.IO.F_OutputStream;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class BufferedOutputStreamDemo {

    public static void main(String[] args) throws IOException {
        String source = "I will go to buffer ";
        byte[] buf = source.getBytes();
        ByteArrayOutputStream byteArrayOutputStream= new ByteArrayOutputStream();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);

        try{
            bufferedOutputStream.write(buf);
            bufferedOutputStream.flush(); // It is important
        } catch (Exception E){
            System.out.println(E.getMessage());
        }

        String destination = byteArrayOutputStream.toString(); // See BufferOutputStream is not responsible to hold data
        System.out.println(destination);
    }
}