class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int letf = 0;
        int right = numbers.length - 1;
        while(letf < right){
            if(numbers[letf]+numbers[right] == target){
                return new int[]{letf+1,right+1};
            }else if(numbers[letf]+numbers[right] < target){
               letf++;
            }else{
               right--;
            }

        }
        return new int[]{};
    }
}