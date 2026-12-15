/*
 * Problem: Subsets (LeetCode #78)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 1 ms (Beats 98.90%)
 * Memory: 43.4 MB (Beats 90.46%)
 * Solved At: 2026-12-15 15:46:08 IST
 * Link: https://leetcode.com/problems/subsets/
 */

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();

        for (int mask = 0; mask < (1 << n); mask++) {
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    list.add(nums[i]);
                }
            }
            ans.add(list);
        }
        return ans;
    }
}