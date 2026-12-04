/*
 * Problem: First Matching Character From Both Ends (LeetCode #3884)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1 ms (Beats 82.46%)
 * Memory: 42.7 MB (Beats 85.84%)
 * Solved At: 2026-12-04 18:38:47 IST
 * Link: https://leetcode.com/problems/first-matching-character-from-both-ends/
 */

class Solution {
    public int firstMatchingIndex(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l <= r) {
            if (s.charAt(l) != s.charAt(r)) {
                l++;
                r--;
            } else {
                return l;
            }
        }
        return -1;
    }
}