public class BalancedBinaryTree {

    public static void main(String[] args) {
        System.out.println(isBalanced(MaxDepth.buildTree(new Integer[]{1,2,2,3,null,null,3,4,null,null,4})));
    }

    public static boolean isBalanced(TreeNode root) {
        if (root==null) return true;

        int max1 = maxDepth(root.left);
        int max2 = maxDepth(root.right);
        if(Math.abs(max1-max2)>1) return false;

        // left
        boolean isLeftBalanced = isBalanced(root.left);
        if(!isLeftBalanced) return false;
        //right
        return isBalanced(root.right);
    }
    public static int maxDepth(TreeNode root) {
        if(root==null) return 0 ;
        int count = 1 ;
        int count2 = 1 ;
        count += maxDepth(root.right);
        count2 += maxDepth(root.left);
        return Math.max(count2, count);
    }
}

