class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        long currentSum = 0;
        long maxSum = 0;

        for (int i = 0; i < nums.length; i++) {
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);
            currentSum += nums[i];
            if (i >= k) {
                int leftElement = nums[i - k];
                freqMap.put(leftElement, freqMap.get(leftElement) - 1);
                if (freqMap.get(leftElement) == 0) {
                    freqMap.remove(leftElement);
                }
                currentSum -= leftElement;
            }
            if (i >= k - 1 && freqMap.size() == k) {
                maxSum = Math.max(maxSum, currentSum);
            }
        }

        return maxSum;
    }
}