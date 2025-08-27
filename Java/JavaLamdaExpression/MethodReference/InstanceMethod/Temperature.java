package JavaCore.LamdaExpression.MethodReference.InstanceMethod;

interface MyFunc<T> {
    boolean func(T v1, T v2);
}

class HighTemp {
    private int hTemp;
    HighTemp(int hTemp){
        this.hTemp = hTemp;
    }
    boolean sameTemp(HighTemp ht2){
        return hTemp == ht2.hTemp;
    }
    boolean lessThanTemp(HighTemp ht2){
        return hTemp < ht2.hTemp;
    }
}



public class Temperature {
    static <T> int counter(T[] vals, MyFunc<T> f, T v) {
        int count = 0;
        for (int i = 0; i < vals.length; i++)
            if (f.func(vals[i], v)) count++;
        return count;
    }

    static HighTemp ht(int val){
        return new HighTemp(val);
    }

    public static void main(String[] args) {
        int samecount, lessthan85;
        HighTemp[] weekDayHigh = {ht(89),ht(82), ht( 90), ht(87), ht(91), ht(83), ht(89)};
        samecount = counter(weekDayHigh,HighTemp::<HighTemp>sameTemp,ht(89));
        lessthan85 = counter(weekDayHigh,HighTemp::lessThanTemp,ht(85));
        System.out.println(samecount + " days has same as 89 degree Fahrenheit");
        System.out.println(lessthan85 + " days has less than 88 degree Fahrenheit");
    }

}
