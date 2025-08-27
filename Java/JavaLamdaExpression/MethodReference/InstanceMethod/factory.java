package JavaCore.LamdaExpression.MethodReference.InstanceMethod;

interface Work {
    void doWork(String person);
}

class WorkingStation {
     void lifting(String person){
        System.out.println(person + " is lifting....");
    }
     void carrying(String person){
        System.out.println(person + " is carrying....");
    }
     void noting(String person){
        System.out.println(person + " is noting....");
    }
}

public class factory{

    static void work(Work w, String person){
        w.doWork(person);
    }

    public static void main(String[] args) {
        WorkingStation BuildingConstruction = new WorkingStation();
        work(BuildingConstruction::noting, "Sayan");
        work(BuildingConstruction::lifting, "Arnab");
        work(BuildingConstruction::carrying, "Sahoo");
    }
}