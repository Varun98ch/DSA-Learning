package Binary_trees;

public class Pre_Post_In_orderIterative {
    //PRE ORDER ITERATIVE
//    class Solution {
//        public List<Integer> preorderTraversal(TreeNode root) {
//            List<Integer> list=new ArrayList<>();
//            Stack<TreeNode> st=new Stack<>();
//            if(root!=null) st.push(root);
//            while(st.size()>0){
//                TreeNode temp=st.pop();
//                list.add(temp.val);
//                if(temp.right!=null) st.add(temp.right);
//                if(temp.left!=null) st.add(temp.left);
//            }
//            return list;
//        }
//    }

    //POST ORDER ITIRATIVE
//    class Solution {
//        public List<Integer> postorderTraversal(TreeNode root) {
//            List<Integer> list=new ArrayList<>();
//            Stack<TreeNode> st=new Stack<>();
//            if(root!=null) st.push(root);
//            while(st.size()>0){
//                TreeNode temp=st.pop();
//                list.add(temp.val);
//                if(temp.left!=null) st.push(temp.left);
//                if(temp.right!=null) st.push(temp.right);
//            }
//            Collections.reverse(list);
//            return list;
//        }
//    }

    //IN ORDER ITERATIVE
//    class Solution {
//        public List<Integer> inorderTraversal(TreeNode root) {
//            List<Integer> list=new ArrayList<>();
//            Stack<TreeNode> st=new Stack<>();
//            TreeNode temp=root;
//            while(true){
//                if(temp!=null){
//                    st.push(temp);
//                    temp=temp.left;
//                }else{
//                    if(st.size()==0) break;
//                    TreeNode top=st.pop();
//                    list.add(top.val);
//                    temp=top.right;
//                }
//            }
//            return list;
//        }
//    }
}
