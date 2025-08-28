package Binary_trees;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.List;

class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        this.val=val;
    }
}
public class inorder_successor_predecessor_in_BST {
    public static TreeNode inorder(TreeNode root, List<Integer> arr){
        if(root==null) return null;
        inorder(root.left,arr);
        arr.add(root.val);
        inorder(root.right,arr);
        return root;
    }
    public static void main(String[] args) {
        TreeNode root=new TreeNode(50);
        TreeNode a=new TreeNode(30);
        TreeNode b=new TreeNode(70);
        root.left=a;
        root.right=b;
        TreeNode c=new TreeNode(20);
        TreeNode d=new TreeNode(40);
        a.left=c;
        a.right=d;
        TreeNode e=new TreeNode(60);
        TreeNode f=new TreeNode(80);
        b.left=e;
        b.right=f;
        List<Integer> arr=new ArrayList<>();
        inorder(root,arr);
        int n=arr.size();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=arr.get(i);
        }
        int target=50;
        Integer pred=null, succ=null;
        for(int i=0;i<n;i++){
            if(target==nums[i]){
                if(i>0) pred=nums[i-1];
                if(i<n-1) succ=nums[i+1];
                break;
            }
        }
        int prednew,succnew;
        if(pred!=null){
            prednew=pred;
            System.out.println(prednew);
        }else{
            System.out.println("none");
        }
        if(succ!=null){
            succnew=succ;
            System.out.println(succnew);
        }else{
            System.out.println("none");
        }
    }

}
