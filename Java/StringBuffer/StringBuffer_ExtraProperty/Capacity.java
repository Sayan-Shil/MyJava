package JavaCore.StringBuffer.StringBuffer_ExtraProperty;

public class Capacity {
    public static void main(String[] args) {

        //StringBuffer is a growable, writable String. It has a special property "Capacity"
        // Capacity of StringBuffer defines the threshold number of character that can be stored in a StringBuffer
        //  Once the Threshold exceeds, then StringBuffer instance with new Capacity of (Prev +1)*2 will be created and
        // old reference variable will be re-assigned.
        //Default capacity = 16

        StringBuffer sb = new StringBuffer();
        System.out.println("Default Capacity : " +sb.capacity());
        StringBuffer sb2 = new StringBuffer("123");
        System.out.println("Capacity after 3 Character as argument  : " +sb2.capacity());
        sb2.append("1234567890123456");
        System.out.println("Capacity after 18th Character : " +sb2.capacity());
        sb2.append("1");
        System.out.println("Capacity after 19th Character : " +sb2.capacity()); // 19+1 = 20*2 = 40


        // HashCode Test to check the Mutability of StringBuffer
        String s = "Java ";
        StringBuffer s2 = new StringBuffer("Java ");
        System.out.println("Before Modification String And Its Hashcode " +s + " " +s.hashCode());
        System.out.println("Before Modification StringBuffer And Its Hashcode " +s2 + " " +s2.hashCode());
        s = s.concat(s);
        s2.append(s2);
        System.out.println("After Modification String And Its Hashcode " +s + " " +s.hashCode());
        System.out.println("After Modification StringBuffer And Its Hashcode " +s2 + " " +s2.hashCode());


        // Length Of StringBuffer
        System.out.println("Length of the StringBuffer sb2 : " +sb2.length());

        // Increase Buffer Size initially if input length is known
        // 0-15--> 16  16-33 --> 34  34-69 --> 70
        StringBuffer sb3 = new StringBuffer();
        System.out.println("Currect Buffer Size : " +sb3.capacity());
        sb3.ensureCapacity(26);
        System.out.println("After 25 Min Capacity Buffer Size : " +sb3.capacity());


        // Restricting Length with setLength() (If > sb.length, add null characters, if < sb.length truncate)
        StringBuffer name = new StringBuffer("Java");
        System.out.println("Before : " +name);
        name.setLength(9);
        System.out.println("After > : " +name);
        name.setLength(3);
        System.out.println("After < : " +name);






    }
}
