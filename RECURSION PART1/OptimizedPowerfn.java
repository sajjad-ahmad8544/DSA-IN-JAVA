public class OptimizedPowerfn {

    public static int optimizedPower(int a, int n){  // O(log n) - corrected comment
        if(n == 0){
            return 1;
        }
        int halfPower = optimizedPower(a, n/2);
        int halfPowerSq = halfPower * halfPower;  // square the half power

        // n is odd
        if(n % 2 != 0){
            halfPowerSq = a * halfPowerSq;
        }
        return halfPowerSq;
    }
    public static void main(String[] args) {
        int a = 2;
        int n = 5;
        System.out.println(optimizedPower(a, n));  // Should print 32 (2^5)
    }
}