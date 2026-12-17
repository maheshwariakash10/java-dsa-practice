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
    int count=0; 
    public int countDominantNodes(TreeNode root) {
        
        // helper( root.val, root);
        if(root== null) return 0;
        if( helper( root.val, root) <=  root.val) count++;
        countDominantNodes(root.left);
        countDominantNodes(root.right);
        return count;

    }
    public int  helper(int x, TreeNode root){
        if( root== null ) return x;
        if( root.val > x) return root.val;
        
        int lh = helper( x, root.left);
        int rh= helper( x, root.right);

        return Math.max(lh, rh);    }
}