public class Constructor {
    public static void main(String[] args) {
        
        //Default constructor
        Student s1 = new Student();
        s1.display();

        //Non-parametrized constructor
        Student s2 = new Student("Sajjad");
        s2.display();

        //Parametrized constructor
        Student s3 = new Student("Kaif", 101);
        s3.display();

        //Copy constructor
        Student s4  = new Student(s3);
        s4.display();
    }
}

class Student{
    String name;
    int roll;

    //Default constructor
    Student(){
        this.name = "Unknown";
        this.roll = 0;
    }

    //Non-parametrized constructor
    Student(String name){
        this.name = name;
        this.roll = 0;
    }

    //Parametrized constructor
     Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }
     
    //copy constructor
    Student(Student s){
        this.name = s.name;
        this.roll = s.roll;
    }

    void display(){
        System.out.println("Name: "+ name + ", Roll: " + roll);
    }
}
