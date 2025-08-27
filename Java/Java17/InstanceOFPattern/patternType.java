package JavaCore.Java17.InstanceOFPattern;

import java.util.Arrays;

public class patternType {
    public static void main(String[] args) {
        Object[] obj = {"Sayan",61,57,25.69,"Bibek","Arka",21,false,true,54,54.23,49.7,true,"Arpan","Arnab"};
        Object[] rand = new Object[10];
        String[] names = new String[10];

        while(true){
            for (int i = 0; i < rand.length; i++) {
                int index  = (int)(Math.random()*10);
                rand[i]=obj[index];
            }
            int i=0;
            for(Object o : rand){
                if(o instanceof String s){
                    names[i++]=s;
                }
            }

            boolean flag = true;

                for (String s : names) {
                    if (s == null) {
                        flag= false;
                        break;
                    }
                }
                if(flag==true) break;


        }

        System.out.println(Arrays.toString(names));

    }
}
