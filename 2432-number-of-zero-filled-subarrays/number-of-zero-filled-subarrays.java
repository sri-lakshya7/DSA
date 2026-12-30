class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long count = 0, num = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                num++;
                count += num;
            } else num = 0;
        }
        return count;
    }
}