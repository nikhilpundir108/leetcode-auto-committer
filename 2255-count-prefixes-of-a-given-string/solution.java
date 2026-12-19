/*
 * Problem: Count Prefixes of a Given String (LeetCode #2255)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1 ms (Beats 97.84%)
 * Memory: 44 MB (Beats 91.85%)
 * Solved At: 2026-12-19 14:29:23 IST
 * Link: https://leetcode.com/problems/count-prefixes-of-a-given-string/
 */

class Solution {
    public int countPrefixes(String[] words, String s) {
        int count = 0;

        for (String str : words) {
            if (s.indexOf(str) == 0) {
                count++;
            }
        }
        return count;
    }
}