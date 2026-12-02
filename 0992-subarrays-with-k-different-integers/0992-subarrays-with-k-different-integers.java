class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return subArray(nums,k) - subArray(nums,k-1);
    }
    public int subArray(int[] nums, int k){
        Map<Integer,Integer> m = new HashMap<>();
        int n = nums.length;
        int count = 0;
        int l = 0;
        for(int i = 0;i<n;i++){
            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
            while(m.size()>k){
                m.put(nums[l],m.get(nums[l])-1);
                if(m.get(nums[l])==0){
                    m.remove(nums[l]);
                }
                l++;
            }
            count += i-l+1;
        }
        return count;
    }
}