
class Solution {
    static void in(TreeNode root, List<Integer> list) {
        if (root != null) {
            in(root.left, list);
            list.add(root.val);
            in(root.right, list);
        }
    }

    public int[] findMode(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        in(root, list);

        HashMap<Integer, Integer> map = new HashMap<>();
        int arrmax = 0;

        for (int i : list) {
            map.put(i, map.getOrDefault(i, 0) + 1);
            arrmax = Math.max(arrmax, map.get(i));
        }

        ArrayList<Integer> anslist = new ArrayList<>();

        for (int i : list) {
            if (map.get(i) == arrmax && !anslist.contains(i)) {
                anslist.add(i);
            }
        }

        int ans[] = new int[anslist.size()];

        for (int i = 0; i < anslist.size(); i++) {
            ans[i] = anslist.get(i);
        }

        return ans;
    }
}
