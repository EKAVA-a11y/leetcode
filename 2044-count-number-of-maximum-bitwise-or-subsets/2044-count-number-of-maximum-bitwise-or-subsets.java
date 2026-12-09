class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int max = 0;
        for (int num : nums) {
            max |= num;
        }
        int count = 0;
        int n = nums.length;
        for (int mask = 1; mask < (1 << n); mask++) {
            int or = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    or |= nums[i];
                }
            }
            if (or == max) {
                count++;
            }
        }
        return count;
    }
}