public class TernaryOper {
    public static void main(String[] args) {
        int number = 4;
        int marks = 35;

        String type = ((number%2) == 0)? "even" : "odd";
        System.out.println(type);

        String reportCard = marks >= 33 ? "PASS" : "FAIL";
        System.out.println(reportCard);
    }
}
