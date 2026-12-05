/*
 * Problem: Two Sum (LeetCode #1)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 2 ms (Beats 99.41%)
 * Memory: 46.9 MB (Beats 27.30%)
 * Solved At: 2026-12-05 15:22:54 IST
 * Link: https://leetcode.com/problems/two-sum/
 */

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        // map.put(-1, 0);
        for (int i = 0; i < n; i++) {
            if (map.containsKey(target - nums[i])) {
                return new int[] { i, map.get(target - nums[i]) };
            } else {
                map.put(nums[i], i);
            }
        }
        return new int[] { -1, -1 };
    }
}