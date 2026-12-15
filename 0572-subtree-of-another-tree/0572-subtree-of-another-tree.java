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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if( subRoot== null) return true;
        if( root== null) return false;

        if( same(root, subRoot) )return true;
        
        
       
        boolean lh=isSubtree(root.left ,subRoot);
        boolean rh=isSubtree(root.right ,subRoot);

        return lh|| rh;
    }

    public boolean same(TreeNode p ,TreeNode q){
        if( p==null && q== null) return true;
        if( p==null || q== null) return false;
        if( p.val!=q.val) return false;

        boolean lh= same( p.left  , q.left);
        boolean rh= same( p.right  , q.right);

        return lh&& rh;
    }
}