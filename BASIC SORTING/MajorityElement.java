class MajorityElement{
    public static int majorityElement(int[] nums){
        int n = nums.length;
        int count = 1;
        int res = nums[0];

        for(int i=1; i<n; i++){
            if(nums[i] == res){
                count++;
            } else{
                count--;
                if(count == 0){
                    count = 1;
                    res = nums[i];
                }
            }
        }
        return res;
    }
    public static void main(String[] args) {
        int[] nums = {2,2,1,1,1,2,2};
        System.out.println(majorityElement(nums));
    }
}