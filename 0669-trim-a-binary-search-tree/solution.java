/*
 * Problem: Trim a Binary Search Tree (LeetCode #669)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 0 ms (Beats 100.00%)
 * Memory: 45.8 MB (Beats 92.47%)
 * Solved At: 2026-12-18 12:34:09 IST
 * Link: https://leetcode.com/problems/trim-a-binary-search-tree/
 */

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if(root==null){
            return null;
        }
        
        if(root.val<low){
            return trimBST(root.right,low,high);
        }
        
        if(root.val>high){
           return trimBST(root.left,low,high);

        }
        
        root.left= trimBST(root.left,low,high);
        root.right=trimBST(root.right,low,high);
        return root;
    }
}