/*
 * Problem: Length of Last Word (LeetCode #58)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 0 ms (Beats 100.00%)
 * Memory: 42.9 MB (Beats 15.90%)
 * Solved At: 2026-12-06 11:35:49 IST
 * Link: https://leetcode.com/problems/length-of-last-word/
 */

class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        if (s.length() == 0) {
            return 0;
        }
        int i = s.length() - 1;
        int count = 0;

        while (i >= 0) {
            char ch = s.charAt(i);
            if (ch != ' ') {
                count++;
                i--;
            } else {
                return count;
            }
        }
        return count;
    }
}