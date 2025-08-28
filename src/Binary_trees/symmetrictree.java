package Binary_trees;

public class symmetrictree {
//    class Solution {
//        public boolean isSymmetric(TreeNode root) {
//            if(root==null) return true;
//            return isMirror(root.left,root.right);
//        }
//        public boolean isMirror(TreeNode p,TreeNode q){
//            if(p==null && q==null) return true;
//            if(p==null || q==null) return false;
//            if(p.val!=q.val) return false;
//            if(isMirror(p.left,q.right)==false) return false;
//            if(isMirror(p.right,q.left)==false) return false;
//            return true;
//        }
//    }

    ///// AAAAAANNNNNDDDDDDDDDD
//    class Solution {
//        public boolean isSymmetric(TreeNode root) {
//            if(root==null) return true;
//            invert(root.right);
//            boolean res=same(root.left,root.right);
//            invert(root.right);
//            return res;
//        }
//        public boolean same(TreeNode p,TreeNode q){
//            if(p==null && q==null) return true;
//            if(p==null || q==null) return false;
//            if(p.val!=q.val) return false;
//            if(same(p.left,q.left)==false) return false;
//            if(same(p.right,q.right)==false) return false;
//            return true;
//        }
//        public void invert(TreeNode root){
//            if(root==null) return;
//            if(root.left==null && root.right==null) return;
//            TreeNode temp=root.left;
//            root.left=root.right;
//            root.right=temp;
//            invert(root.left);
//            invert(root.right);
//        }
//    }
}
