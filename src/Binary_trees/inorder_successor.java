package Binary_trees;
class TreeNode2{
    int val;
    TreeNode2 left;
    TreeNode2 right;
    TreeNode2(int val){
        this.val=val;
    }
}
public class inorder_successor {
    public static TreeNode2 successor(TreeNode2 root,int s){
        TreeNode2 succ=null;
        while(root!=null){
            if(s>=root.val){
                root=root.right;
            }else{
                succ=root;
                root=root.left;
            }
        }
        return succ;
    }
    public static void main(String[] args) {
        TreeNode2 root=new TreeNode2(50);
        TreeNode2 a=new TreeNode2(30);
        TreeNode2 b=new TreeNode2(70);
        root.left=a;
        root.right=b;
        TreeNode2 c=new TreeNode2(20);
        TreeNode2 d=new TreeNode2(40);
        a.left=c;
        a.right=d;
        TreeNode2 e=new TreeNode2(60);
        TreeNode2 f=new TreeNode2(80);
        b.left=e;
        b.right=f;
        TreeNode2 ans=successor(root,50);
        System.out.println(ans.val);
    }
}
