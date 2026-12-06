/*
 * Problem: Rotate Array (LeetCode #189)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 6 ms (Beats 29.97%)
 * Memory: 268.4 MB (Beats 48.22%)
 * Solved At: 2026-12-06 11:18:52 IST
 * Link: https://leetcode.com/problems/rotate-array/
 */

class Solution {
    public void rotate(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        int x = n - k;
        rotate(nums, 0, x - 1);
        rotate(nums, x, n - 1);
        rotate(nums, 0, n - 1);
    }
}