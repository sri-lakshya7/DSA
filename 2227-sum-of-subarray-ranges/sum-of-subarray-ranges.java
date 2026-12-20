class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            long smallest = nums[i], largest = nums[i];
            for (int j = i; j < nums.length; j++) {
                smallest = Math.min(smallest, nums[j]);
                largest = Math.max(largest, nums[j]);

                sum += largest - smallest;
            }
        }
        return sum;
    }
}