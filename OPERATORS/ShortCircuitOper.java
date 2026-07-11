public class ShortCircuitOper {
    public static void main(String[] args) {
        int a = 5;
        if(a>10 && ++a >5){
            System.out.println("Inside");
        }
        System.out.println(a);
    }
}
