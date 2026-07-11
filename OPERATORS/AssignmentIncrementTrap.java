public class AssignmentIncrementTrap {
    public static void main(String[] args) {
        int a = 5;
        int b = a++ + ++a;
        System.out.println(a);
    }
}
