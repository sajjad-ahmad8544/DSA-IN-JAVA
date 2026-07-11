public class DefaultConstructor {
    public static void main(String[] args) {

         Student s = new Student();  //default constructor
         System.out.println(s.name);
         System.out.println(s.roll);
    }
}

class Student{
    String name;
    int roll;

}
