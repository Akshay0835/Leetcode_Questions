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
    static TreeNode res=null;
    static void markparents(TreeNode root,Map<TreeNode,TreeNode> map,int target){
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode curr=q.poll();
            if(curr.val==target){
                res=curr;
            }
            if(curr.left!=null){
                map.put(curr.left,curr);
                q.offer(curr.left);
            }
            if(curr.right!=null){
                map.put(curr.right,curr);
                q.offer(curr.right);
            }
        }
    }
    public int amountOfTime(TreeNode root, int start) {
        Map<TreeNode,TreeNode> map=new HashMap<>();
        Map<TreeNode,Boolean> vis=new HashMap<>();
        markparents(root,map,start);
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(res);
        int time=0;
        while(!q.isEmpty()){
            int size=q.size();
            int p=0;
            for(int i=0;i<size;i++){
                TreeNode curr=q.poll();
                vis.put(curr,true);
                if(curr.left!=null&&vis.get(curr.left)==null){
                    p=1;
                    q.offer(curr.left);
                    vis.put(curr.left,true);
                }
                if(curr.right!=null&&vis.get(curr.right)==null){
                    p=1;
                    q.offer(curr.right);
                    vis.put(curr.right,true);
                }
                if(map.get(curr)!=null&&vis.get(map.get(curr))==null){
                    p=1;
                    q.offer(map.get(curr));
                    vis.put(map.get(curr),true);
                }
            }
            if(p==1){
                time++;
            }
        }
        return time;
    }
}