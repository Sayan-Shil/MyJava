package JavaCore.Java17.Records;

record Student(String name , int roll , char sec , int sem, String dept){}
record Teacher(String name , int ID , String dept){}

public class TestRecord {
    public static void main(String[] args) {
        Student[] student= new Student[5];
        Teacher[] teacher= new Teacher[2];

        student[0] = new Student("Sayan Shil",61,'A',2,"CSE");
        student[1] = new Student("Bibek Barik",62,'A',2,"CSE");
        student[2] = new Student("Arnab Bhattacharya",57,'A',2,"CSE");
        student[3] = new Student("Shuvradip Chakrabarty",34,'A',2,"CSE");
        student[4] = new Student("Arkaprava Roy",01,'B',2,"IT");

        teacher[0]= new Teacher("Lionel Messi", 23105689, "CSE");
        teacher[1]= new Teacher("Christiano Ronaldo", 2316972, "IT");

        System.out.println(teacher[0].name());
    }
}
