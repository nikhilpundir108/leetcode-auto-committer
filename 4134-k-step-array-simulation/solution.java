/*
 * Problem: K-Step Array Simulation (LeetCode #4134)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 8 ms (Beats 12.90%)
 * Memory: 46.5 MB (Beats 80.03%)
 * Solved At: 2026-12-06 11:15:39 IST
 * Link: https://leetcode.com/problems/k-step-array-simulation/
 */

class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;

        for (int i = 0; i < k; i++) {
            int[] temp = nums.clone();
            for (int j = 0; j < n; j++) {
                if ((j > 0) && nums[j] > nums[j - 1]) {
                    temp[j] = temp[j] + 1;
                }
                if ((j < n - 1) && nums[j] <= nums[j + 1]) {
                    temp[j] = temp[j] - 1;
                }
            }
            nums = temp;
        }
        return nums;
    }
}