public class Getithbit {

    public static int getIthBit(int n, int i){
        int BitMask = 1<<i;
        if((n & BitMask) == 0){
            return 0;
        }
        return 1;
    }
    public static void main(String[] args) {
        System.out.println(getIthBit(10, 2));
        
    }
}
