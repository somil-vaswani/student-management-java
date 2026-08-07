import java.util.*;

public class Codechef
{
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) {
            this.val = val;
        }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
        TreeNode rtwo = new TreeNode(3);
        TreeNode rone = new TreeNode(2,rtwo,null);
        TreeNode root = new TreeNode(1,null,rone);

    public List < Integer > inorderTraversal(TreeNode root) {
        if (root == null) {
            return null;
        }
        List < Integer > l1 = new ArrayList < > ();
        l1.addAll(inorderTraversal(root.left));
        l1.add(root.val);
        l1.addAll(inorderTraversal(root.right));
        return l1;
    }
    public static void main(String[] args) throws java.lang.Exception
    {
        
        System.out.println(new Codechef().inorderTraversal(new Codechef().root));



    }
}