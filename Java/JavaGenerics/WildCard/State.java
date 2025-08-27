package JavaCore.Generics.WildCard;

public class State<T extends Number> {
    T[] nums;
    State(T[] nums){
        this.nums = nums;
    }

    double average(){
        double avg=0.0;
        for (int i = 0; i < nums.length; i++) {
            avg+= nums[i].doubleValue();
        }
        return avg/nums.length;
    }

    boolean isSameAverageWithoutWild(State<T> ob2){
        if(average()==ob2.average())
            return true;
        return false;
    }
    boolean isSameAverageWithWild(State<?> ob2){
        if(average()==ob2.average())
            return true;
        return false;
    }
}
