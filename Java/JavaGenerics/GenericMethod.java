package JavaCore.Generics;

import java.util.Comparator;

public class GenericMethod {
    public static <T extends Comparable<T> , V extends T> void checkElement(T object , V[] arr){

        for (int i = 0; i < arr.length; i++) {
           if(arr[i].equals(object)){
               System.out.println(true);
               return;
           }
        }
        System.out.println(false);
    }

    public static void main(String[] args) {
        Integer[] nums= {1,2,3,4,5,6,7,8,9};
        String[] str = {"Sayan" , "Bibek" , "Arnab", "Sahoo" , "Shuvra" , "Arka" , "Arpan"};
        Float[] flt = {1.2f,1.6f,3.5f};
        Double[] dbls = {2.4,2.6,2.4,5.2};

        checkElement(3,nums);
        checkElement(3.2f,flt);
        checkElement("Sayan",str);


    }
}
