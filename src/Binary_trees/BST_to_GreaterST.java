package Binary_trees;

//public class BST_to_GreaterST {
//}
//class Solution {
//    private void inorder(TreeNode root,List<TreeNode> arr){
//        if(root==null) return ;
//        inorder(root.left,arr);
//        arr.add(root);
//        inorder(root.right,arr);
//    }
//    public TreeNode bstToGst(TreeNode root) {
//        List<TreeNode> arr=new ArrayList<>();
//        inorder(root,arr);
//        int n=arr.size();
//        for(int i=n-2;i>=0;i--){
//            arr.get(i).val += arr.get(i+1).val;
//        }
//        return root;
//    }
//}

//METHOD2
//class Solution {
//    static int sum;
//    private void reverseinorder(TreeNode root){
//        if(root==null) return ;
//        reverseinorder(root.right);
//        root.val=root.val+sum;
//        sum=root.val;
//        reverseinorder(root.left);
//    }
//    public TreeNode bstToGst(TreeNode root) {
//        sum=0;
//        reverseinorder(root);
//        return root;
//    }
//}