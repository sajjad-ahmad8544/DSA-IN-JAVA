public class Updateithbit {
    
    public static int clearIthBit(int n, int i){
        int BitMask = ~(1 << i);
        return n & BitMask;
    }

    public static int updateIthBit(int n, int i, int newBit){
        n = clearIthBit(n, i);   //  no "int" here
        int BitMask = newBit << i;
        return n | BitMask;
    }
    public static void main(String[] args) {
        System.out.println(updateIthBit(10, 2, 1));
    }
}
