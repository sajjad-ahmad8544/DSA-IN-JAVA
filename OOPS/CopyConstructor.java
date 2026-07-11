

public class CopyConstructor {
    
    public static void main(String[] args) {
        Student s1 = new Student("Sajjad", 101);
        Student s2 = new Student(s1);  

        System.out.println(s2.name);
        System.out.println(s2.roll);
    }
}

class Student{
    String name;
    int roll;

    Student(String n, int r){
       name = n;
       roll = r;
    }

    Student(Student s){
        name = s.name;
        roll = s.roll;
    }
}