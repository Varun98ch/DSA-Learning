package Binary_trees;

class TreeNode1{
    int val;
    TreeNode1 left;
    TreeNode1 right;
    TreeNode1(int val){
        this.val=val;
    }
}
public class inorder_predecessor {
    public static TreeNode1 predecessor(TreeNode1 root,int p){
        TreeNode1 pred=null;
        while (root != null) {
            if (p<= root.val) {
                // Go left, because all values on right are >= root.val
                root = root.left;
            } else {
                // root is a potential predecessor
                pred = root;
                root = root.right;
            }
        }

        return pred;
    }
    public static void main(String[] args) {
        TreeNode1 root=new TreeNode1(50);
        TreeNode1 a=new TreeNode1(30);
        TreeNode1 b=new TreeNode1(70);
        root.left=a;
        root.right=b;
        TreeNode1 c=new TreeNode1(20);
        TreeNode1 d=new TreeNode1(40);
        a.left=c;
        a.right=d;
        TreeNode1 e=new TreeNode1(60);
        TreeNode1 f=new TreeNode1(80);
        b.left=e;
        b.right=f;
        TreeNode1 res=predecessor(root,50);
        System.out.println(res.val);
    }
}
