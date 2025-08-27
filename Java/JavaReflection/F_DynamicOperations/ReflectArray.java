package JavaReflection.F_DynamicOperations;

import java.lang.reflect.Array;
import java.util.Scanner;

public class ReflectArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // 1️⃣Get array type and size
            System.out.println("Insert Array type (e.g., java.lang.Integer, java.lang.Double, java.lang.String):");
            String type = scanner.nextLine().trim();

            System.out.println("Insert Array Size:");
            int size = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            // 2️⃣ Load class dynamically
            Class<?> ArrayType;
            try {
                ArrayType = Class.forName(type);
            } catch (ClassNotFoundException e) {
                System.out.println("Oops! Class Not Found");
                return;
            }

            // 3️⃣ Create dynamic array
            Object typeArray = Array.newInstance(ArrayType, size);

            // 4️⃣ Populate array
            for (int i = 0; i < size; i++) {
                System.out.print("Enter value for index " + i + ": ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    System.out.println("Empty input, storing null/default");
                }

                Object value = null;

                try {
                    if (ArrayType == Integer.class) value = Integer.parseInt(input);
                    else if (ArrayType == Double.class) value = Double.parseDouble(input);
                    else if (ArrayType == Float.class) value = Float.parseFloat(input);
                    else if (ArrayType == Long.class) value = Long.parseLong(input);
                    else if (ArrayType == Short.class) value = Short.parseShort(input);
                    else if (ArrayType == Byte.class) value = Byte.parseByte(input);
                    else if (ArrayType == Boolean.class) value = Boolean.parseBoolean(input);
                    else if (ArrayType == String.class) value = input;
                    else System.out.println("Type not handled, storing null");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input format, storing null/default");
                }

                // 5️⃣ Set value in array
                Array.set(typeArray, i, value);
            }

            // 6️⃣ Print array contents dynamically
            System.out.println("\nArray Contents:");
            for (int i = 0; i < size; i++) {
                System.out.println(Array.get(typeArray, i));
            }

        } finally {
            scanner.close();
        }
    }
}
