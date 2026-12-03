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
    static int sum=0;
    static void solve(TreeNode root,TreeNode prev){
        if(root!=null){
            solve(root.left,root);
            if(root==prev.left&&(root.left==null&&root.right==null)){
                sum+=root.val;
            }
            solve(root.right,root);
        }
    } 
    public int sumOfLeftLeaves(TreeNode root) {
        TreeNode prev=root;
        sum=0;
        solve(root,prev);
        return sum;
    }
}