public class MajorityElement {
    public static int majorityElement(int arr[]){
        int n = arr.length;
        int majority = arr[0];
        int count = 1;
        for(int i=1; i<n; i++){
            if(arr[i] == majority){
                count++;
            } else {
                count--;
                if(count == 0){
                    majority = arr[i];
                    count = 1;
                    majority = arr[i];
                }
            }
        }
        return majority;
    }
    public static void main(String[] args) {
        int arr[] = {2,2,1,1,1,2,2};
        System.out.println("Majority Element is: " + majorityElement(arr));
    }
}
