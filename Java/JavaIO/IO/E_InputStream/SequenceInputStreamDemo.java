package JavaIO.IO.E_InputStream;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.Enumeration;
import java.util.Vector;

class  InputStreamEnumerator implements Enumeration<FileInputStream>{
    private Enumeration<String> files;

    public InputStreamEnumerator(Vector<String> files){
        this.files = files.elements();
    }

    @Override
    public boolean hasMoreElements() {
        return files.hasMoreElements();
    }

    @Override
    public FileInputStream nextElement() {
        try{
            return new FileInputStream(files.nextElement().toString());
        } catch (IOException io){
            System.out.println(io.getMessage());
            return null;
        }
    }
}

public class SequenceInputStreamDemo {
    public static final String DIR = "/home/sayan/IdeaProjects/MyJava/Java/JavaIO/SavedFile";

    public static void main(String[] args) {
        int c;
        Vector<String> files = new Vector<>();
        files.addElement(DIR + "/" + "file1.txt");
        files.addElement(DIR + "/" + "file2.txt");
        files.addElement(DIR + "/" + "file3.txt");

        InputStreamEnumerator inputStreamEnumerator = new InputStreamEnumerator(files);

        try (InputStream inputStream = new SequenceInputStream(inputStreamEnumerator)) {
            try {
                while ((c = inputStream.read()) != -1) {
                    System.out.print((char) c);
                }
            } catch (IOException | NullPointerException e) {
                System.out.println(e.getMessage());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
