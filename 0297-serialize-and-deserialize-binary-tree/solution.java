/*
 * Problem: Serialize and Deserialize Binary Tree (LeetCode #297)
 * Difficulty: Hard
 * Language: Java
 * Runtime: 7 ms (Beats 98.38%)
 * Memory: 47.7 MB (Beats 37.48%)
 * Solved At: 2026-12-17 22:34:30 IST
 * Link: https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 */

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    StringBuilder sb = new StringBuilder();

    public void solve(TreeNode root) {
        if (root == null) {
            sb.append("#,");
            return;
        }
        sb.append(root.val).append(",");
        solve(root.left);
        solve(root.right);
    }

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        sb.setLength(0);
        solve(root);
        return sb.toString();
    }

    String[] ans;
    int idx = 0;

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        idx = 0;
        ans = data.split(",");
        return solve2();
    }

    public TreeNode solve2() {
        if (ans[idx].equals("#")) {
            idx++;
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(ans[idx]));
        idx++;
        root.left = solve2();
        root.right = solve2();

        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));