public class StaticKeyword {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.collegeName = "KCET";
        System.out.println(s1.collegeName);

        Student s2 = new Student();
        System.out.println(s2.collegeName);  // same value because static
    }
}

class Student {
    static String collegeName;  // shared variable
    String name;
    int age;

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return this.name;
    }
}
