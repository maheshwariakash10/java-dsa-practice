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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> li= new ArrayList<>();
        helper(li, root);
        return li;

    }
    public void helper( List<Integer> li, TreeNode root ){
        if(root== null) return ;
        helper(li,root.left);
        helper(li, root.right);
        li.add(root.val);
    }
}