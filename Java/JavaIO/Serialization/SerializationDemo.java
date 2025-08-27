package JavaIO.Serialization;

import java.io.*;

class Serial implements Serializable {
    String serialName;
    transient int serialNumber;
    double serialPrice;

    public Serial(String serialName, int serialNumber, double serialPrice) {
        this.serialName = serialName;
        this.serialNumber = serialNumber;
        this.serialPrice = serialPrice;
    }

    @Override
    public String toString() {
        return "Serial{" +
                "serialName='" + serialName + '\'' +
                ", serialNumber=" + serialNumber +
                ", serialPrice=" + serialPrice +
                '}';
    }
}

public class SerializationDemo {
    public static void main(String[] args) {
        try(ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("/home/sayan/IdeaProjects/MyJava/Java/JavaIO/Serialization/SerializeStorage"))){
            Serial firstSerial = new Serial("Book",696,599.99);
            System.out.println("Our Serialised Object : " +firstSerial);

            outputStream.writeObject(firstSerial);
            outputStream.flush();

        }catch (IOException e){
            System.out.println("IO Exception caught during File Accessing");
        }

        try(ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("/home/sayan/IdeaProjects/MyJava/Java/JavaIO/Serialization/SerializeStorage"))){

            ObjectInputFilter myFilter = ObjectInputFilter.Config.createFilter("JavaIO.Serialization.Serial;!*");
            inputStream.setObjectInputFilter(myFilter);
            Serial getSerial = (Serial) inputStream.readObject();
            System.out.println("Got An Object : " +getSerial);

        }catch (IOException  | ClassNotFoundException e){
            System.out.println("IO Exception caught during File Accessing");
        }
    }
}
