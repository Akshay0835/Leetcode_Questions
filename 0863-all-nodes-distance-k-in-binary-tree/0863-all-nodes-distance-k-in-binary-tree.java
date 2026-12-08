/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    static void parenttrack(TreeNode root,Map<TreeNode,TreeNode> map,TreeNode target){
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode curr=q.poll();
            if(curr.left!=null){
                q.offer(curr.left);
                map.put(curr.left,curr);
            }
            if(curr.right!=null){
                q.offer(curr.right);
                map.put(curr.right,curr);
            }
        }
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode,TreeNode> map=new HashMap<>();
        parenttrack(root,map,target);
        Map<TreeNode,Boolean> vis=new HashMap<>();
        Queue<TreeNode> q=new LinkedList<>();
        int dis=0;
        q.offer(target);
        while(!q.isEmpty()){
            int size=q.size();
            if(dis==k){
                break;
            }
            dis++;
            for(int i=0;i<size;i++){
                TreeNode curr=q.poll();
                vis.put(curr,true);
                if(curr.left!=null&&vis.get(curr.left)==null){
                    vis.put(curr.left,true);
                    q.offer(curr.left);
                }
                if(curr.right!=null&&vis.get(curr.right)==null){
                    vis.put(curr.right,true);
                    q.offer(curr.right);
                }
                if(map.get(curr)!=null&&vis.get(map.get(curr))==null){
                    q.offer(map.get(curr));
                    vis.put(map.get(curr),true);
                }
            }
        }
        List<Integer> ans=new ArrayList<>();
        while(!q.isEmpty()){
            TreeNode node=q.poll();
            ans.add(node.val);
        }
        return ans;
    }
}