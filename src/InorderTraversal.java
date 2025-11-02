import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class InorderTraversal {
    public static void main(String[] args) {
        TreeNode treeNode  = new TreeNode(1,null,new TreeNode(2,new TreeNode(3),null));
        System.out.println(inorderTraversal(treeNode));
    }

    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        inorder(root,res);
        return res;

    }

    private static void inorder(TreeNode node,List<Integer> res ) {
        if(node==null) return ;
        inorder(node.left,res);
        res.add(node.val);
        inorder(node.right,res);
    }
}
