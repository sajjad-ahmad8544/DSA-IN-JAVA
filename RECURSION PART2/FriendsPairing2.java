public class FriendsPairing2 {
    public static int countPairings(int n){
        if(n == 1){
            return 1;
        }
        if(n == 2){
            return 2;
        }
        int leave_alone = countPairings(n-1);
        int pair_up  = (n-1) * countPairings(n-2);
        return leave_alone + pair_up;
    }

    public static void main(String[] args) {
        
        int n = 10;
        int ans = countPairings(n);
        System.out.println(ans);
    }
}
