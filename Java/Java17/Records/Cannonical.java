package JavaCore.Java17.Records;

record Student2(String name , int roll , char sec , int sem, String dept){
    public Student2 {
        name =  name.trim();
        dept=dept.trim();
        if(dept.equals("CSE")) dept= "Computer Science And Engineering";
        if(dept.equals("IT")) dept= "Information Technology";
    }
}
record Teacher2(String name , int ID , String dept){}

public class Cannonical {
    public static void main(String[] args) {
        Student2[] student= new Student2[5];
        Teacher2[] teacher= new Teacher2[2];

        student[0] = new Student2("Sayan Shil",61,'A',2,"CSE");
        student[1] = new Student2("Bibek Barik",62,'A',2,"CSE");
        student[2] = new Student2("Arnab Bhattacharya",57,'A',2,"CSE");
        student[3] = new Student2("Shuvradip Chakrabarty",34,'A',2,"CSE");
        student[4] = new Student2("Arkaprava Roy",01,'B',2,"IT");

        teacher[0]= new Teacher2("Lionel Messi", 23105689, "CSE");
        teacher[1]= new Teacher2("Christiano Ronaldo", 2316972, "IT");

        System.out.println(student[0]);
    }
}
