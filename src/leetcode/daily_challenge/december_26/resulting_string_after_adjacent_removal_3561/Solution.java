package leetcode.daily_challenge.december_26.resulting_string_after_adjacent_removal_3561;

public class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++) {
            if(sb.length() != 0 
            && (Math.abs(s.charAt(i) - sb.charAt(sb.length() - 1)) == 1
            || Math.abs(s.charAt(i) - sb.charAt(sb.length() - 1)) == 25)) {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}
