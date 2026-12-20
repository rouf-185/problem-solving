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
    public long sumSubarray(int[] arr, boolean getMin) {
        Stack<Integer> stack = new Stack<>();
        long ans = 0L;
        for(int i = 0; i < arr.length; i++) {
            while(!stack.isEmpty() && (getMin ? arr[stack.peek()] >= arr[i] : arr[stack.peek()] <= arr[i])) {
                int poppedIdx = stack.pop();
                int left = !stack.isEmpty() ? poppedIdx - stack.peek() : poppedIdx + 1;
                int right = i - poppedIdx;
                ans += (long)arr[poppedIdx] * (long)(left * right);
            }
            stack.push(i);
        }
        while(!stack.isEmpty()) {
            int poppedIdx = stack.pop();
            int left = !stack.isEmpty() ? poppedIdx - stack.peek() : poppedIdx + 1;
            int right = arr.length - poppedIdx;
            ans += (long)arr[poppedIdx] * (long)(left * right);
        }
        return ans;
    }
    public long subArrayRangesII(int[] nums) {
        long ans = sumSubarray(nums, false) - sumSubarray(nums, true);
        return ans;
    }
}
