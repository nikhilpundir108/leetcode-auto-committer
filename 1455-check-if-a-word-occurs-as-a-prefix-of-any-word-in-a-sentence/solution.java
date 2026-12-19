/*
 * Problem: Check If a Word Occurs As a Prefix of Any Word in a Sentence (LeetCode #1455)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 0 ms (Beats 100.00%)
 * Memory: 42.2 MB (Beats 57.07%)
 * Solved At: 2026-12-19 14:36:04 IST
 * Link: https://leetcode.com/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/
 */

class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {
        int ans = 1;
        String[] s = sentence.split(" ");

        for (String str : s) {
            if (str.indexOf(searchWord) == 0) {
                return ans;
            }
            ans++;
        }
        return -1;
    }
}