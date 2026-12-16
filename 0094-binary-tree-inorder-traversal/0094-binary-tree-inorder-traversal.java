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
    public List<Integer> inorderTraversal(TreeNode root) {
        Stack<TreeNode> st= new Stack<>();
        ArrayList<Integer> li= new ArrayList<>();
        if(root==null) return li;
        
        TreeNode tp= root;
        while(true){
            if( tp!= null){
                st.push(tp);
                tp= tp.left;
            }
            else{// matalab tp mera null ho gaya he 
                if(st.isEmpty()) break;
                 tp= st.pop();
                 li.add(tp.val);
                 tp= tp.right;

            }

            
        }
            return li;
        
    }
}