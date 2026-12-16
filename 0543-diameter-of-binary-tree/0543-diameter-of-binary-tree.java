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
    int diameter=0; 
    public int diameterOfBinaryTree(TreeNode root) {
       if( root== null) return 0 ; 
       int lft= helper(root.left);
       int rgt= helper( root.right);

       diameter= Math.max(diameter, lft+rgt);
       diameterOfBinaryTree(root.left);
       diameterOfBinaryTree(root.right);
       return diameter;
    }
    public int helper(TreeNode node){
       if(node==null) return 0;
        int lh=  helper (node.left);
        int rh=  helper (node.right);
        return 1+Math.max(lh, rh);
    }
}