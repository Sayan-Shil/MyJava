package JavaCore.StringBuffer.StringBuilder;

public class StringBuilders {
    public static StringBuilder sd = new StringBuilder();

    public static void main(String[] args) {
        for (int j = 0; j < 1000; j++) {
            sd.setLength(0); // Clear string

            Thread t1 = new Thread(() -> {
                for (int i = 0; i < 1000; i++) {
                    sd.append("0");
                    Thread.yield(); // <-- force context switch
                }
            });

            Thread t2 = new Thread(() -> {
                for (int i = 0; i < 1000; i++) {
                    sd.append("1");
                    Thread.yield();
                }
            });

            t1.start();
            t2.start();
            try {
                t1.join();
                t2.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (sd.length() != 2000) {
                System.out.println("🚨 Mismatch on iteration " + j + ": Length = " + sd.length());
                System.out.println("Result: " + sd);
                break;
            }
        }
    }
}
