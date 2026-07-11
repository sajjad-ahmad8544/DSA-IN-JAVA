public class Majority {
    public static int majorityElement(int arr[]){
        int n = arr.length;
        int majority = arr[0];
        int count = 1;

        for(int i=1; i<n; i++){
            if(arr[i] == majority){
                count++;
            } else{
                count--;
                if(count == 0){
                    majority = arr[i];
                    count = 1;
                }
            }
        }
        return majority;
    }
    public static void main(String[] args) {
        int[] arr = {3, 3, 4, 2, 4, 4, 2, 4, 4};
        System.out.println("Majority element is: " + majorityElement(arr));
    }
}
