public class Q501 {
    public static int[] findMode(TreeNode root) {
        return null;
    }

    private static void retrieve(TreeNode root) {
        if (root == null) {
            return;
        }

        retrieve(root.left);
        retrieve(root.right);
        System.out.print(root.val + ", ");
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);

        root.left = node1;
        root.right = node2;

        retrieve(root);
    }
}

