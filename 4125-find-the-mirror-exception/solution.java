/*
 * Problem: Find the Mirror Exception (LeetCode #4125)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 5 ms (Beats 53.37%)
 * Memory: 45.8 MB (Beats 90.46%)
 * Solved At: 2026-11-29 08:48:49 IST
 * Link: https://leetcode.com/problems/find-the-mirror-exception/
 */

class Solution {
    public int rev(int num) {
        int rev = 0;
        while (num > 0) {
            int k = num % 10;
            rev = rev * 10 + k;
            num = num / 10;
        }
        return rev;
    }

    public int findMirrorException(int[] nums) {
        int n = nums.length;
        int ans = -1;
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        for (int num : set) {
            int k = rev(num);
            if (!set.contains(k)) {
                return num;
            }
        }
        return ans;
    }
}