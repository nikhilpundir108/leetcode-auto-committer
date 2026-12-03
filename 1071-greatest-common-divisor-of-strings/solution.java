/*
 * Problem: Greatest Common Divisor of Strings (LeetCode #1071)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1 ms (Beats 95.36%)
 * Memory: 43.2 MB (Beats 54.42%)
 * Solved At: 2026-12-02 18:42:18 IST
 * Link: https://leetcode.com/problems/greatest-common-divisor-of-strings/
 */

class Solution {
    public int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }

    public String gcdOfStrings(String str1, String str2) {

        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        int len = gcd(str1.length(), str2.length());

        return str1.substring(0, len);
    }
}