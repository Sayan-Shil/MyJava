package JavaCore.LamdaExpression.MethodReference.StaticMethod;

 interface Work {
    void doWork(String person);
}

class WorkingStation {
    static void lifting(String person){
        System.out.println(person + " is lifting....");
    }
    static void carrying(String person){
        System.out.println(person + " is carrying....");
    }
    static void noting(String person){
        System.out.println(person + " is noting....");
    }
}

public class factory{

     static void work(Work w, String person){
         w.doWork(person);
     }

    public static void main(String[] args) {
         work(WorkingStation::noting, "Sayan");
         work(WorkingStation::carrying, "Bibek");
         work(WorkingStation::lifting, "Arnab");
    }
}
