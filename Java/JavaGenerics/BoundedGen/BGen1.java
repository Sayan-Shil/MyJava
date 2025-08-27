package JavaCore.Generics.BoundedGen;

public class BGen1<T> {
    T[] nums;
    BGen1(T[] nums){
        this.nums = nums;
    }

    double getAverage(){
        double avg = 0.0;
        for (int i = 0; i < nums.length; i++) {
          //  avg = nums[i].doubleValue();
        }
        return avg/nums.length;
    }
}
