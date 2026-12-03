
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<TreeNode> qu = new LinkedList<>();

        qu.offer(root);

        boolean flag = true;

        while (!qu.isEmpty()) {

            int size = qu.size();

            List<Integer> ans = new ArrayList<>();

            for (int i = 0; i < size; i++) {

                TreeNode curr = qu.poll();

                if (flag) {
                    ans.add(curr.val);
                } else {
                    ans.add(0, curr.val);
                }

                if (curr.left != null) {
                    qu.offer(curr.left);
                }

                if (curr.right != null) {
                    qu.offer(curr.right);
                }
            }

            result.add(ans);

            flag = !flag;
        }

        return result;
    }
}