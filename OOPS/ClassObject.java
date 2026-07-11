public class ClassObject {
    public static void main(String[] args) {
        
        //Creating objects
        Student s1 = new Student();
        Student s2 = new Student();

        //Initializing object values
        s1.name = "Sajjad";
        s1.roll = 101;

        s2.name = "Kaif";
        s2.roll = 102;

        //Calling object methods
        s1.display();
        s2.display();
    }
}

//class definition
class Student{
    String name;
    int roll;

    void display(){
        System.out.println("Name: "+ name + ", Roll: " + roll);
    }
}
