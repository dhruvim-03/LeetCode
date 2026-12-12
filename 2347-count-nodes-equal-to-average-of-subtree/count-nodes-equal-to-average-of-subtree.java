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
    private int matchCount = 0;

    public int averageOfSubtree(TreeNode root) {
        dfs(root);
        return matchCount;
    }

    // Returns int[]{subtreeSum, subtreeNodeCount}
    private int[] dfs(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }

        int[] left = dfs(node.left);
        int[] right = dfs(node.right);

        int totalSum = left[0] + right[0] + node.val;
        int totalCount = left[1] + right[1] + 1;

        // Integer division rounds down toward zero, and all node values are >= 0
        int avg = totalSum / totalCount;
        if (node.val == avg) {
            matchCount++;
        }

        return new int[]{totalSum, totalCount};
    }
}