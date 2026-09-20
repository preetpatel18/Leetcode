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
    int recur(TreeNode node, int nodeVal) {
        if (node == null) return 0;
        int count = 0;

        if (node.val >= nodeVal) count ++;

        nodeVal = Math.max(nodeVal, node.val);

        count += recur(node.left, nodeVal);
        count += recur(node.right, nodeVal);
        return count;
    }

    public int goodNodes(TreeNode root) {
        return recur(root, root.val);
    }
}
