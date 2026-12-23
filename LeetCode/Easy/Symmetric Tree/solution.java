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
    public boolean isSymmetric(TreeNode root) {
        if(root == null) return true;
        
        mirror(root.left);
        return isIdentical(root.left,root.right);
        
    }

    
    public boolean isIdentical(TreeNode p, TreeNode q) {

            // compare values in two trees 

            if(p == null && q == null) return true;
            if(p == null || q == null) return false;

            if(p.val != q.val) return false;

            if(!isIdentical(p.left , q.left)) return false;
            return isIdentical(p.left , q.left) && isIdentical(p.right , q.right);
        }
        
    void mirror(TreeNode root) {
            if(root == null) return;
            TreeNode temp = root.left;
            root.left = root.right;
            root.right = temp;
            mirror(root.left);
            mirror(root.right);
    }
}


