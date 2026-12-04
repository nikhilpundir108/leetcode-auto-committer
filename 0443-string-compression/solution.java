/*
 * Problem: String Compression (LeetCode #443)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 1 ms (Beats 99.93%)
 * Memory: 45.1 MB (Beats 37.85%)
 * Solved At: 2026-12-03 20:54:14 IST
 * Link: https://leetcode.com/problems/string-compression/
 */

class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int idx = 0;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = i; j < n; j++) {
                if (chars[i] == chars[j]) {
                    count++;
                } else {
                    break;
                }
            }
            chars[idx++] = chars[i];
            if (count > 1) {
                for (char digit : String.valueOf(count).toCharArray()) {
                    chars[idx++] = digit;
                }
            }
            i += count - 1;
        }
        return idx;
    }
}