public class Occurrences {
    public static void main(String[] args) {
        int arr[] = {1,2,2,2,3,5,7,2,8,2};
        int key = 2; 
        int count = 0;

        for(int i=0; i<arr.length; i++){
            if(arr[i] == key){
                count++;
            }
        }
        System.out.println("Total occurrences of " + key + " : " + count);
    }
}
