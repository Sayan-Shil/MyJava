package JavaIO.IO.F_OutputStream;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class PrintStreamDemo {
    public static final String DIR = "/home/sayan/IdeaProjects/MyJava/Java/JavaIO/SavedFile";
    public static void main(String[] args) {

        // Default Java PrintStream
        System.out.println("Hello");
        System.out.println(System.out.getClass().getName());

//        // Custom PrintStream
//        try(PrintStream printStream = new PrintStream(DIR + "/CustomPrint")){
//            printStream.println("Hello");
//            printStream.println("Java");
//        }catch (IOException ie){
//            System.out.println("Exception caught");
//        }

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        try(PrintStream printStream = new PrintStream(byteArrayOutputStream,true)){
            printStream.println("Hello World");
            System.out.println(printStream); // PrintStream is not responsible to store data
        }

        System.out.println(byteArrayOutputStream);

    }
}
