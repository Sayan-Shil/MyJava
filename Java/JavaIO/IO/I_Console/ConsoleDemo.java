package JavaIO.IO.I_Console;

import java.io.Console;

public class ConsoleDemo {
    public static void main(String[] args) {

        Console console = System.console();
        if(console==null){
            System.out.println("May Be IDE Interrupting...");
            return;
        }
        // Using readLine()
        String name = console.readLine("Enter your name: ");
        System.out.println("Hello, " + name);

        // Using readPassword()
        char[] passwordChars = console.readPassword("Enter your password: ");
        String password = new String(passwordChars);
    }
}
