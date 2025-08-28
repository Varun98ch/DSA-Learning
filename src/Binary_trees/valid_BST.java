package Binary_trees;

//public class valid_BST {
//}
//METHOD1
//class Solution {
//    private long max(TreeNode root){
//        if(root==null) return Long.MIN_VALUE;
//        long a=root.val;
//        long lefttree=max(root.left);
//        long righttree=max(root.right);
//        return Math.max(a,Math.max(lefttree,righttree));
//    }
//    private long min(TreeNode root){
//        if(root==null) return Long.MAX_VALUE;
//        long a =root.val;
//        long left=min(root.left);
//        long right=min(root.right);
//        return Math.min(a,Math.min(left,right));
//    }
//    public boolean isValidBST(TreeNode root) {
//        if(root==null) return true;
//        if(root.val<=max(root.left)) return false;
//        if(root.val>=min(root.right)) return false;
//        return isValidBST(root.left) && isValidBST(root.right);
//    }
//}


//METHOD2
//class Solution {
//    private void inorder(TreeNode root, List<Integer> arr){
//        if(root==null) return ;
//        inorder(root.left,arr);
//        arr.add(root.val);
//        inorder(root.right,arr);
//    }
//    public boolean isValidBST(TreeNode root) {
//        if(root==null) return true;
//        List<Integer> arr=new ArrayList<>();
//        inorder(root,arr);
//        for(int i=1;i<arr.size();i++){
//            if(arr.get(i)<=arr.get(i-1)) return false;
//        }
//        return true;
//    }
//}

////METHOD3
//class Solution {
//    static boolean flag;
//    private long max(TreeNode root){
//        if(root==null) return Long.MIN_VALUE;
//        long leftmax=max(root.left);
//        if(leftmax>=root.val) flag =false;
//        long rightmax=max(root.right);
//        return Math.max(root.val,Math.max(leftmax,rightmax));
//    }
//    private long min(TreeNode root){
//        if(root==null) return Long.MAX_VALUE;
//        long leftmin=min(root.left);
//        long rightmin=min(root.right);
//        if(rightmin<=root.val) flag=false;
//        return Math.min(root.val,Math.min(leftmin,rightmin));
//    }
//    public boolean isValidBST(TreeNode root) {
//        flag=true;
//        max(root);
//        min(root);
//        return flag;
//    }
//}
