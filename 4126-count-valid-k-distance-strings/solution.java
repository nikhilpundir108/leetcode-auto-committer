/*
 * Problem: Count Valid K-Distance Strings (LeetCode #4126)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 35 ms (Beats 48.29%)
 * Memory: 42.4 MB (Beats 23.89%)
 * Solved At: 2026-11-29 09:06:01 IST
 * Link: https://leetcode.com/problems/count-valid-k-distance-strings/
 */


class Solution {
    public int countValidStrings(int n, int k) {
        long mod = 1000000007L;
        long ans = 1;

        int valid = n - k;
        int j = 0;
        int num = 26;

        for (int i = 0; i < n; i++) {
            if (j < valid) {
                num = 25;
                j++;
            } else {
                num = 26;
            }

            ans = (ans * num) % mod;
        }

        return (int) ans;
    }
}
