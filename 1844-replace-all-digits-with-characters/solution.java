/*
 * Problem: Replace All Digits with Characters (LeetCode #1844)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1 ms (Beats 53.92%)
 * Memory: 42.6 MB (Beats 22.29%)
 * Solved At: 2026-12-13 13:14:54 IST
 * Link: https://leetcode.com/problems/replace-all-digits-with-characters/
 */

class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (Character.isLetter(s.charAt(i))) {
                sb.append(s.charAt(i));
            } else {
                char k = (char) (s.charAt(i - 1) + s.charAt(i) - '0');
                sb.append(k);
            }
        }
        return sb.toString();
    }
}