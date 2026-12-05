/*
 * Problem: Time Needed to Receive Candy (LeetCode #4130)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 2 ms (Beats 50.00%)
 * Memory: 41.7 MB (Beats 100.00%)
 * Solved At: 2026-12-05 23:58:35 IST
 * Link: https://leetcode.com/problems/time-needed-to-receive-candy/
 */

class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        numChildren += 1;
        int time = -5;
        while (true) {
            if (numAdults >= 4 && numChildren >= 8) {
                numAdults -= 4;
                numChildren -= 8;
            } else {
                if (numAdults < 4) {
                    numChildren -= (4 - numAdults);
                    numChildren -= 8;
                    numAdults = 0;
                } else {
                    numAdults -= 4;
                    numChildren -= 8;
                }
            }

            time += 5;
            if (numChildren <= 0) {
                return time;
            }
        }

    }
}