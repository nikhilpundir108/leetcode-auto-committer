/*
 * Problem: Remove Element (LeetCode #27)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 0 ms (Beats 100.00%)
 * Memory: 42.4 MB (Beats 98.33%)
 * Solved At: 2026-12-06 10:43:33 IST
 * Link: https://leetcode.com/problems/remove-element/
 */

class Solution {
    public int removeElement(int[] nums, int val) {
        int n = nums.length;
        int count = 0;
        int k = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] != val) {
                nums[k++] = nums[i];
                count++;
            }
        }
        return count;
    }
}