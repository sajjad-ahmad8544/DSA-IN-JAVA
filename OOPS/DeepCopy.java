public class DeepCopy {
    public static void main(String[] args) {
        
        Student s1 = new Student("Sajjad");
        s1.marks[0] = 90;

        Student s2 = new Student(s1);
        s1.marks[0] = 100;

        System.out.println(s2.marks[0]);
    }
}

class Student{
    String name;
    int[] marks;

    //Deep copy constructor
    Student(Student s){
        this.name = s.name;
        this.marks = new int[s.marks.length];

        for(int i=0; i<marks.length; i++){
            this.marks[i] = s.marks[i];
        }
    }

    Student(String name){
        this.name = name;
        this.marks = new int[3];
    }
}