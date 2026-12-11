class Solution {
    public int totsum(int[] nums, int n){
        int sum = 0;
        for(int i = 0;i<n;i++){
            sum+=nums[i];
        }
        return sum;
    }
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int sum = totsum(nums,n);
        int leftsum = 0;
        for(int i = 0;i<n;i++){
            int ans = sum - leftsum - nums[i];
            if(ans == leftsum){
                return i;
            }
            leftsum+=nums[i];
        }
        return -1;
    }
}