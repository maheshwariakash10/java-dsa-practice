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
    public void flatten(TreeNode root) {
        if(root==null) return;
        List<Integer> li= new ArrayList<>();
        preOrder(root, li);

       // Original root ko hi first value dekar chain yahin se shuru karo
        root.val = li.get(0);
        root.left = null;

        TreeNode curr = root;
        for (int i = 1; i < li.size(); i++) {
            curr.right = new TreeNode(li.get(i));
            curr = curr.right;
        }
    }
    public void  preOrder(TreeNode root, List<Integer> li){
        if( root== null) return ;
        li.add(root.val);
        preOrder(root.left, li);
        preOrder(root.right, li);
    }
    // public TreeNode flatten(List<Integer> li, int idx){
    //     if( idx== li.size()) return null;
         
    //      TreeNode x= new TreeNode(li.get(idx));
    //      x.left=null;
    //      x.right= flatten( li, idx+1);
    //      return x;
    // }

}