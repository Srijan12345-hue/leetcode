class Solution {
    public TreeNode replaceValueInTree(TreeNode root) {
        if (root == null) return null;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        root.val = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            int nextLevelSum = 0;

            List<TreeNode> children = new ArrayList<>();
            List<Integer> siblingSums = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                int siblingSum = 0;

                if (curr.left != null) siblingSum += curr.left.val;
                if (curr.right != null) siblingSum += curr.right.val;

                if (curr.left != null) {
                    children.add(curr.left);
                    siblingSums.add(siblingSum);
                    nextLevelSum += curr.left.val;
                }

                if (curr.right != null) {
                    children.add(curr.right);
                    siblingSums.add(siblingSum);
                    nextLevelSum += curr.right.val;
                }
            }

            for (int i = 0; i < children.size(); i++) {
                children.get(i).val = nextLevelSum - siblingSums.get(i);
                q.offer(children.get(i));
            }
        }

        return root;
    }
}