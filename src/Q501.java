import java.util.ArrayList;
import java.util.List;

public class Q501 {
    private int currentCount = 0;
    private int maxCount = 0;
    private TreeNode prevNode = null;

    public int[] findMode(TreeNode root) {
        currentCount = 0;
        maxCount = 0;
        prevNode = null;
        List<Integer> modes = new ArrayList<>();
        inOrderTraverse(root, modes);

        int[] result = new int[modes.size()];
        for (int i = 0; i < modes.size(); i++) {
            result[i] = modes.get(i);
        }
        return result;
    }

    private void inOrderTraverse(TreeNode currentNode, List<Integer> modes) {
        if (currentNode == null) {
            return;
        }

        inOrderTraverse(currentNode.left, modes);

        if (prevNode != null && prevNode.val == currentNode.val) {
            currentCount++;
        } else {
            currentCount = 1;
        }

        if (currentCount == maxCount) {
            modes.add(currentNode.val);
        } else if (currentCount > maxCount) {
            maxCount = currentCount;
            modes.clear();
            modes.add(currentNode.val);
        }

        prevNode = currentNode;

        inOrderTraverse(currentNode.right, modes);
    }
}

