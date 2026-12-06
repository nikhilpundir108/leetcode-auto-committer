/*
 * Problem: Remove Duplicates from Sorted Array II (LeetCode #80)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 1 ms (Beats 63.92%)
 * Memory: 48.2 MB (Beats 58.15%)
 * Solved At: 2026-12-06 10:53:38 IST
 * Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int count = 1;
        int k = 1;
        int c = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[k++] = nums[i];
                count++;
                c = 1;
            } else {
                c++;
                if (c <= 2) {
                    nums[k++] = nums[i];
                    count++;
                }
            }
        }
        return count;
    }
}