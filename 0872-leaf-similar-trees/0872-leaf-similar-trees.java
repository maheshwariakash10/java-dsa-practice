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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> li1= new ArrayList<>();
        ArrayList<Integer> li2= new ArrayList<>();
        toLeaf(root1, li1 );
        toLeaf(root2, li2 );
        return li1.equals(li2);
        
    }
    public void toLeaf(TreeNode root, List<Integer> li ){
        if(root== null) return;
        if(root.left==null && root.right==null ) {
            li.add(root.val);
            return;
        }
        toLeaf(root.left, li );
        toLeaf(root.right, li );
    }
    
}