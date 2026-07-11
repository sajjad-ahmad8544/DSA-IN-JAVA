public class ParametrizedConstructor {
    public static void main(String[] args) {
        
        Student s1 = new Student("Sajjad", 2304151);
        System.out.println(s1.name);
        System.out.println(s1.roll);
    }
}

class Student{
    String name;
    int roll;

    Student(String n, int r){
        name = n;
        roll = r;
    }
}
