package JavaIO.IO.E_InputStream;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.PushbackInputStream;

public class PushBackInputStreamDemo {

    public static void main(String[] args) {
        try {
            String text = "ABCDEF";
            byte[] data = text.getBytes();

            // Example 1: Using default constructor (pushback buffer size = 1)
            PushbackInputStream pis1 = new PushbackInputStream(new ByteArrayInputStream(data));
            System.out.println("=== Example 1: unread(int b) ===");
            int ch1 = pis1.read();
            System.out.println("Read: " + (char) ch1); // A
            pis1.unread(ch1); // push back 'A'
            System.out.println("Unread and then read again: " + (char) pis1.read());
            pis1.close();

            // Example 2: Using constructor with custom buffer size
            PushbackInputStream pis2 = new PushbackInputStream(new ByteArrayInputStream(data), 4);
            System.out.println("\n=== Example 2: unread(byte[] b) ===");
            byte[] buf2 = new byte[3];
            pis2.read(buf2); // read "ABC"
            System.out.println("Read first 3: " + new String(buf2));
            pis2.unread(buf2); // push back "ABC"
            byte[] reread2 = new byte[3];
            pis2.read(reread2); // read them again
            System.out.println("After unread, re-read: " + new String(reread2));
            pis2.close();

            // Example 3: Using unread(byte[] b, int off, int len)
            PushbackInputStream pis3 = new PushbackInputStream(new ByteArrayInputStream(data), 6);
            System.out.println("\n=== Example 3: unread(byte[] b, off, len) ===");
            byte[] buf3 = new byte[4];
            pis3.read(buf3); // read "ABCD"
            System.out.println("Read first 4: " + new String(buf3));
            pis3.unread(buf3, 2, 2); // push back "CD" only
            byte[] reread3 = new byte[2];
            pis3.read(reread3);
            System.out.println("After unread (only 'CD'), re-read: " + new String(reread3));
            pis3.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
