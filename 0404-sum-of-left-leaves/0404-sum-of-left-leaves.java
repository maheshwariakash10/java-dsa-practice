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
    int sum =0; 
    public int sumOfLeftLeaves(TreeNode root) {
        ckm(root, false);
        return sum;
    }
    public void ckm(TreeNode root , boolean check) {
        if(root == null) return;

        // Check if current node is a leaf
        if(root.left == null && root.right == null && check==true) {
            sum += root.val;
            return;
        }

        ckm(root.left, true);
        ckm(root.right, false);
    }
}