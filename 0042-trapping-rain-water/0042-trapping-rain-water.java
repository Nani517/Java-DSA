class Solution {
    public int trap(int[] height) {
        int l = 0;
        int r = height.length-1;
        int water = 0;
        int lm = height[l];
        int rm = height[r];
        while(l<r){
            if(lm < rm){
                l++;
                lm = Math.max(lm,height[l]);
                water = water + lm - height[l];
            }else{
                r--;
                rm = Math.max(rm,height[r]);
                water = water + rm - height[r];
            }
        }
        return water;
    }
}