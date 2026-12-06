class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1){
            return 0;
        }
        int count = 0;
        int a = 0;
        int p = 1;
        for(int b = 0 ;b<nums.length ; b++){
            p *=nums[b];
            while(p >= k){
                p /= nums[a];
                a++;
            }
            count += (b-a+1);
        }
        return count;
    }
}