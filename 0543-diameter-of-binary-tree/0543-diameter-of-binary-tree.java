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
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        int leftd = diameterOfBinaryTree(root.left);
        int leftH = height(root.left);
        int rightd = diameterOfBinaryTree(root.right);
        int rightH = height(root.right);
        
        int self = leftH + rightH ;
        return Math.max(self,Math.max(leftd,rightd));
    }
    public int height(TreeNode root){
        if(root==null) return 0;
        return 1+ Math.max(height(root.left),height(root.right));
    }
}