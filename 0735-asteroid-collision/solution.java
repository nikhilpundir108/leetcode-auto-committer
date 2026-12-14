/*
 * Problem: Asteroid Collision (LeetCode #735)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 5 ms (Beats 67.71%)
 * Memory: 46.5 MB (Beats 34.89%)
 * Solved At: 2026-12-14 13:34:30 IST
 * Link: https://leetcode.com/problems/asteroid-collision/
 */

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> st = new Stack<>();

        for (int a : asteroids) {
            boolean flag = true;

            while (!st.isEmpty() && a < 0 && st.peek() > 0) {

                if (Math.abs(a) > Math.abs(st.peek())) {
                    st.pop();
                } else if (Math.abs(a) == Math.abs(st.peek())) {
                    st.pop();
                    flag = false;
                    break;
                } else {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                st.add(a);
            }
        }

        int[] ans = new int[st.size()];

        for (int i = ans.length - 1; i >= 0; i--) {
            ans[i] = st.pop();
        }

        return ans;
    }
}
