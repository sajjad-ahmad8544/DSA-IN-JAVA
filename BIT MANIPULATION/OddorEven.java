public class OddorEven {

    public static void OddOrEven(int n){
           int BitMask = 1;
           if((n & BitMask) == 0){
            System.out.println("Even");
           } else{
            System.out.println("Odd");
           }

    }
    public static void main(String[] args) {
        OddOrEven(3);
        OddOrEven(11);
        OddOrEven(14);
        
    }
}
