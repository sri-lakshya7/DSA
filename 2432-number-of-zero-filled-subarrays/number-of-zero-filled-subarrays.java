class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long count = 0;
        int num = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) num++;
            else {
                count += fact(num);
                // System.out.println(i + ": " + count);
                num = 0;
            }
        }
        count += fact(num);
        return count;
    }

    private long fact(int num) {
        long factorial = 0;
        for (int i = num; i >= 1; i--) {
            factorial += i;
        }
        return factorial;
    }
}