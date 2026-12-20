package leetcode.daily_challenge.december_26.sum_of_subarray_ranges_2104;

public class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0L;
        for(int i = 0; i < nums.length; i++) {
            int min = nums[i];
            int max = nums[i];
            for(int j = i; j < nums.length; j++) {
                min = Math.min(nums[j], min);
                max = Math.max(nums[j], max);
                ans += (long)(max - min);
            }
        }
        return ans;
    }
}
