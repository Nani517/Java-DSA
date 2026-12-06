class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int cs = 0;
        int j =0;
        while(j<nums.length){
            if(nums[j] == 1){
                cs++;
            }else{
                max = Math.max(max,cs);
                cs=0;
            }
            j++;
        }
        max = Math.max(max,cs);
        return max;
    }
}