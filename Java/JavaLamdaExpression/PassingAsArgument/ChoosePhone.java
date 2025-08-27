package JavaCore.LamdaExpression.PassingAsArgument;

public interface ChoosePhone {
    int test(int n);
}

class NeverEnding {
    public static void checkEqual(ChoosePhone s1 , ChoosePhone s2, int s , int p, String name , String name2 ){
        if (s1.test(s) >= s2.test(p)){
            System.out.println(" Choose " +name2);
            System.out.println("Total Saved " + (s1.test(s) - s2.test(p)));
        } else {
            System.out.println(" Choose " +name);
            System.out.println("Total Saved " + (s2.test(p) - s1.test(s)));
        }
    }

    public static void main(String[] args) {
     checkEqual(
                realme-> realme - realme*29/100 - 5000 ,
             POCO-> POCO - POCO*40/100 - 3500 ,
                36999,
               39999,
             "realme",
             "POCO"
        );

    }
}
