import java.util.LinkedList;
import java.util.Queue;

public class MaxDepth {

    public static void main(String[] args) {
        System.out.println(maxDepth(buildTree(new Integer[]{-8,-6,7,6,null,null,null,null,5})));
    }

    public static int maxDepth(TreeNode root) {
        if(root==null) return 0 ;
        int count = 1 ;
        int count2 = 1 ;
        count += maxDepth(root.right);
        count2 += maxDepth(root.left);
        return Math.max(count2, count);
    }

    public static TreeNode buildTree(Integer[] nodes) {
        if (nodes == null || nodes.length == 0) return null;

        TreeNode root = new TreeNode(nodes[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (!queue.isEmpty() && i < nodes.length) {
            TreeNode current = queue.poll();

            // Add left child if exists
            if (nodes[i] != null) {
                current.left = new TreeNode(nodes[i]);
                queue.offer(current.left);
            }
            i++;

            // Add right child if exists
            if (i < nodes.length && nodes[i] != null) {
                current.right = new TreeNode(nodes[i]);
                queue.offer(current.right);
            }
            i++;
        }
        return root;
    }
}


