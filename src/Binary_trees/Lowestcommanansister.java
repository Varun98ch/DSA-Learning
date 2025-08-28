package Binary_trees;

public class Lowestcommanansister {
//    class Solution {
//        public boolean exist(TreeNode root,TreeNode node){
//            if(root==null) return false;
//            if(root==node) return true;
//            return exist(root.left,node) || exist(root.right,node);
//        }
//        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//            if( root==null || p==root ||q==root) return root;
//            boolean pLiesInList=exist(root.left,p);
//            boolean qLiesInList=exist(root.left,q);
//            if(pLiesInList==true && qLiesInList==true) return lowestCommonAncestor(root.left,p,q);
//            if(pLiesInList==false && qLiesInList==false) return lowestCommonAncestor(root.right,p,q);
//            else return root;
//        }
//    }
}
