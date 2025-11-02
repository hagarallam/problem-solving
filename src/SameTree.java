public class SameTree {


    public static void main(String[] args) {
        TreeNode p = null;
        TreeNode q = new TreeNode(0);
        System.out.println(isSameTree(p, q));
    }

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        boolean sameLeftTree = true, sameRightTree = true;

        if (p != null && q!=null) {
            if(p.val != q.val) return false;

            // compare left
            sameLeftTree = isSameTree(p.left, q.left);

            // compare right
            sameRightTree = isSameTree(p.right, q.right);
        }
        else if( (p != null && q==null) ||(p == null && q!=null)) return false;
        return sameRightTree&&sameLeftTree;
    }


}


class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}



