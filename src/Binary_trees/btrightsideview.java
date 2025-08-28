package Binary_trees;

public class btrightsideview {
//    class Solution {
//        public int level(TreeNode root){
//            if(root==null) return 0;
//            return 1+Math.max(level(root.left),level(root.right));
//        }
//        public void preorder(TreeNode root,int level,List<Integer> list){
//            if(root==null) return ;
//            list.set(level,root.val);
//            preorder(root.left,level+1,list);
//            preorder(root.right,level+1,list);
//        }
//        public List<Integer> rightSideView(TreeNode root) {
//            int n=level(root);
//            List<Integer> list=new ArrayList<>();
//            for(int i=0;i<n;i++){
//                list.add(0);
//            }
//            preorder(root,0,list);
//            return list;
//        }
//    }
}
