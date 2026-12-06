class Solution {
    public int longestOnes(int[] nums, int k) {
        int j = 0;
        int zeros = 0;
        for(int i =0;i<nums.length;i++){
            if(nums[i] ==0){
                zeros++;
            }
            if(zeros > k){
                if(nums[j] == 0){
                    zeros--;
                }
                j++;
            }
        }
        return nums.length-j;
    }
}