class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int s = 0;
        int l = 0;
        int minlength = Integer.MAX_VALUE;
        for(int r = 0 ;r < nums.length;r++){
            s  += nums[r];
            while(s>=target){
               minlength =  Math.min(minlength,r-l+1);
                s -= nums[l];
                l++;
            }
        }
        return minlength == Integer.MAX_VALUE ? 0 : minlength;
    }
}