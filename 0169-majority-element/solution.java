/*
 * Problem: Majority Element (LeetCode #169)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 24 ms (Beats 5.46%)
 * Memory: 54.5 MB (Beats 96.49%)
 * Solved At: 2026-12-06 10:59:01 IST
 * Link: https://leetcode.com/problems/majority-element/
 */

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i]) + 1);
            } else {
                map.put(nums[i], 1);
            }
        }

        for (int key : map.keySet()) {
            if (map.get(key) > n / 2) {
                return key;
            }
        }
        return -1;
    }
}