public class TowerOfHanoi {

    public static void towerOfHanoi(int n, char from_rod, char to_rod, char helper_rod){
        //Base case
        if(n == 0){
            return;
        }

        towerOfHanoi(n-1, from_rod,helper_rod , to_rod);
    
        System.out.println("Move disk " + n + "from rod " +
                           from_rod + "to rod " + to_rod
                    );
        towerOfHanoi(n-1, from_rod, to_rod, helper_rod);
    }
    public static void main(String[] args){
        int N = 3;
        towerOfHanoi(N, 'A', 'C', 'B');
        
    }
}
