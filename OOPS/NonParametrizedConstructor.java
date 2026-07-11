public class NonParametrizedConstructor {
    public static void main(String[] args) {
        
            Student s1 = new Student();
            System.out.println(s1.name);
            System.out.println(s1.roll);
    }
}

class Student{
    String name;
    int roll;
    
    Student(){  //No argument constructor
        name = "Sajjad";
        roll = 2304151;
    }
}