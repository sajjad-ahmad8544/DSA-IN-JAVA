public class PracticeQs5 {
    public static void main(String[] args) {
        Human h = new Human();
        h.setAge(25);
        h.setName("Nitin");

        System.out.println(h.getName());
    }
}

class Human{
    private int age;
    private String name;

    public void setAge(int a) {
        age = a;
    }

    public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }
}