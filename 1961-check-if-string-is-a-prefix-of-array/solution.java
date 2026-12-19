/*
 * Problem: Check If String Is a Prefix of Array (LeetCode #1961)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1 ms (Beats 99.27%)
 * Memory: 43.6 MB (Beats 26.41%)
 * Solved At: 2026-12-19 14:23:56 IST
 * Link: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        StringBuilder sb = new StringBuilder();

        for (String str : words) {
            sb.append(str);
            if (s.equals(sb.toString())) {
                return true;
            }
        }
        return false;
    }
}