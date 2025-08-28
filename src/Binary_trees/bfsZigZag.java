package Binary_trees;

public class bfsZigZag {
//    class Solution {
//        public int level(TreeNode root){
//            if(root==null) return 0;
//            return 1+Math.max(level(root.left),level(root.right));
//        }
//        public class Pair{
//            TreeNode node;
//            int level;
//            Pair(TreeNode node,int level){
//                this.node=node;
//                this.level=level;
//            }
//        }
//        public void zigzag(TreeNode root,List<List<Integer>> ans){
//            if(root==null) return;
//            Queue<Pair> q=new LinkedList<>();
//            q.add(new Pair(root,0));
//            // boolean lefttoright=true;
//            while(q.size()>0){
//                Pair front=q.remove();
//                TreeNode temp=front.node;
//                int lvl=front.level;
//                if(lvl%2==0){
//                    ans.get(lvl).add(temp.val);
//                }else{
//                    ans.get(lvl).add(0,temp.val);
//                }
//                if(temp.left!=null) q.add(new Pair(temp.left,lvl+1));
//                if(temp.right!=null) q.add(new Pair(temp.right,lvl+1));
//            }
//        }
//        public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
//            List<List<Integer>> ans=new ArrayList<>();
//            int levels=level(root);
//            for(int i=0;i<levels;i++){
//                List<Integer> list=new ArrayList<>();
//                ans.add(list);
//            }
//            zigzag(root,ans);
//            return ans;
//        }
//    }
}
