class Solution {
    public int findGCD(int[] nums) {
        int minimum = nums[0];
        int maximum = nums[0];
        for(int i = 0; i < nums.length; i++){
            minimum = Math.min(nums[i],minimum);
            maximum = Math.max(nums[i],maximum);
        }
        while(maximum % minimum != 0){
            int rem = maximum % minimum;
            maximum = minimum;
            minimum = rem;
        }
        return minimum;
    }
}