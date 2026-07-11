public class CharIntCasting {
    public static void main(String[] args) {
        char ch = 'A';
        int num = ch;

        int x = 66;
        char letter = (char)x;

        System.out.println("Char to int: " + num);
        System.out.println("Int to char: " + letter);
    }
}
