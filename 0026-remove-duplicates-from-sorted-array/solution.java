/*
 * Problem: Remove Duplicates from Sorted Array (LeetCode #26)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1 ms (Beats 96.66%)
 * Memory: 46 MB (Beats 90.88%)
 * Solved At: 2026-12-06 10:46:58 IST
 * Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int k = 1;
        int count = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[k++] = nums[i];
                count++;
            }
        }
        return count;
    }
}