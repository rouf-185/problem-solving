package leetcode.daily_challenge.december_26.minimum_deletions_for_at_most_k_distinct_characters_3545;

public class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for(char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        Arrays.sort(count);
        int ans = 0;
        for(int i = 26 - k - 1; i >= 0; i--) {
            ans += count[i];
        }
        return ans;
    }
}
