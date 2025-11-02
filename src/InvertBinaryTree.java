import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class InvertBinaryTree {

    public static void main(String[] args) {
        TreeNode treeNode = createSampleTree();
        printTree(invertTree(treeNode));
    }

    public static TreeNode invertTree(TreeNode root) {
        if(root==null) return null;
        TreeNode treeNode = new TreeNode(root.val);
        treeNode.right = invertTree(root.left);
        treeNode.left = invertTree(root.right);
        return treeNode;
    }





    public static TreeNode createSampleTree() {
        // Manually constructing the tree based on the input [4,2,7,1,3,6,9]
        TreeNode node1 = new TreeNode(1);
        TreeNode node3 = new TreeNode(3);
        TreeNode node6 = new TreeNode(6);
        TreeNode node9 = new TreeNode(9);

        TreeNode node2 = new TreeNode(2, node1, node3);
        TreeNode node7 = new TreeNode(7, node6, node9);

        TreeNode root = new TreeNode(4, node2, node7);


        //TreeNode root = new TreeNode(2,new TreeNode(1),new TreeNode(3));
        return root;
    }
    public static void printTree(TreeNode root) {
        // Helper function to print the tree (optional for visualization).
        if (root == null) {
            System.out.println("[]");
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<String> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node != null) {
                result.add(String.valueOf(node.val));
                queue.add(node.left);
                queue.add(node.right);
            } else {
                result.add("null");
            }
        }

        // Trim trailing nulls for cleaner output
        while (result.get(result.size() - 1).equals("null")) {
            result.remove(result.size() - 1);
        }

        System.out.println(result);
    }
}
