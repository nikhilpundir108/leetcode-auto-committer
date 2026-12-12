/*
 * Problem: Replace Elements in an Array (LeetCode #2295)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 39 ms (Beats 73.67%)
 * Memory: 142.4 MB (Beats 43.66%)
 * Solved At: 2026-12-11 20:41:07 IST
 * Link: https://leetcode.com/problems/replace-elements-in-an-array/
 */

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] opr : operations) {
            int index = map.get(opr[0]);

            nums[index] = opr[1];

            map.remove(opr[0]);
            map.put(opr[1], index);
        }

        return nums;
    }
}