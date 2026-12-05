/*
 * Problem: Resulting String After Adjacent Removals (LeetCode #3561)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 93 ms (Beats 66.06%)
 * Memory: 47.5 MB (Beats 76.15%)
 * Solved At: 2026-12-05 15:15:39 IST
 * Link: https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 */

class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int n = sb.length();

            if (n > 0 && (Math.abs(sb.charAt(n - 1) - ch) == 1 || Math.abs(sb.charAt(n - 1) - ch) == 25)) {
                sb.deleteCharAt(n - 1);
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}