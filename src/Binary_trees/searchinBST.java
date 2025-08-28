package Binary_trees;

//public class searchinBST {
//}
//class Solution {
//    public TreeNode searchBST(TreeNode root, int val) {
//        if(root==null) return null;
//        if(root.val<val){
//            return searchBST(root.right,val);
//        }else if(root.val>val){
//            return searchBST(root.left,val);
//        }else{
//            return root;
//        }
//    }
//}

//method2
//class Solution {
//    public int rangeSumBST(TreeNode root, int low, int high) {
//        if(root==null) return 0;
//        if(root.val<low) return rangeSumBST(root.right,low,high);
//        if(root.val>high) return rangeSumBST(root.left,low,high);
//        return root.val + rangeSumBST(root.left,low,high) +rangeSumBST(root.right,low,high);
//    }
//}