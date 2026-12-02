/*
 * Problem: Roman to Integer (LeetCode #13)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 5 ms (Beats 81.41%)
 * Memory: 45.7 MB (Beats 85.81%)
 * Solved At: 2026-12-01 22:43:14 IST
 * Link: https://leetcode.com/problems/roman-to-integer/
 */

class Solution {
    public int romanToInt(String s) {
        int n = s.length();
        int prev = 0;
        int ans = 0;

        for (int i = n - 1; i >= 0; i--) {
            int curr = 0;

            switch (s.charAt(i)) {
                case 'I':
                    curr = 1;
                    break;

                case 'V':
                    curr = 5;
                    break;
                case 'X':
                    curr = 10;
                    break;

                case 'L':
                    curr = 50;
                    break;
                case 'C':
                    curr = 100;
                    break;

                case 'D':
                    curr = 500;
                    break;
                case 'M':
                    curr = 1000;
                    break;
            }

            if (prev > curr) {
                ans -= curr;
            } else {
                ans += curr;
            }

            prev = curr;
        }
        return ans;
    }
}