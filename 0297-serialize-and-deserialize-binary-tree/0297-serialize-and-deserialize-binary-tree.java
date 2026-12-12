
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null) return "";

        Queue<TreeNode> q = new LinkedList<>();
        StringBuilder sb = new StringBuilder();

        q.offer(root);

        while(!q.isEmpty()) {
            TreeNode node = q.poll();

            if(node == null) {
                sb.append("n ");
                continue;
            }

            sb.append(node.val).append(" ");

            q.offer(node.left);
            q.offer(node.right);
        }

        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        if(data.isEmpty()) return null;

        String arr[] = data.split(" ");

        Queue<TreeNode> q = new LinkedList<>();

        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        q.offer(root);

        int i = 1;

        while(!q.isEmpty() && i < arr.length) {

            TreeNode parent = q.poll();

            // Left child
            if(!arr[i].equals("n")) {
                TreeNode left = new TreeNode(Integer.parseInt(arr[i]));
                parent.left = left;
                q.offer(left);
            }
            i++;

            // Right child
            if(i < arr.length && !arr[i].equals("n")) {
                TreeNode right = new TreeNode(Integer.parseInt(arr[i]));
                parent.right = right;
                q.offer(right);
            }
            i++;
        }

        return root;
    }
}
