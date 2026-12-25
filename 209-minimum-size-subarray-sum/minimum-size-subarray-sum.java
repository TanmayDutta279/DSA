class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int low = 0;
        int high = 0;
        int minlen = Integer.MAX_VALUE;
        int sum = 0;
        while(high<n){
            sum+=nums[high];
            while(sum>=target){
                int len = high-low+1;
                minlen = Math.min(minlen,len);
                sum = sum - nums[low];
                low++;
            }
            high++;
        }
        if(minlen == Integer.MAX_VALUE){
            return 0;
        }
        else{
            return minlen;
        }
    }
}