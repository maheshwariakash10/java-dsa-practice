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
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> li= new ArrayList<>();
        inOrder(root, li);
        // Collection.sort(li);
        return createTree(li, 0, li.size()-1);
    }
    public  void inOrder(TreeNode root, List<Integer> li){
        if(root==null) return ;
        
        inOrder(root.left, li);
        li.add(root.val);
        inOrder(root.right, li);
    }

    public TreeNode createTree( List<Integer> li, int low , int high){
        if( low> high) return null;

        int mid= (low+high)/2;
        TreeNode x = new TreeNode(li.get(mid));
        x.left= createTree(li, low,  mid-1);
        x.right= createTree(li, mid+1,  high);

        return x;
    }
}