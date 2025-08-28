package Binary_trees;

import java.util.LinkedList;
import java.util.Queue;

public class PreInPostTraversal {
    public static class Node{
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val=val;
        }
    }
    public static void Pre(Node root){
        if(root==null) return ;
        System.out.print(root.val+" ");
        Pre(root.left);
        Pre(root.right);
    }
    public static void In(Node root){
        if(root==null) return;
        In(root.left);
        System.out.print(root.val+" ");
        In(root.right);
    }
    public static void Post(Node root){
        if(root==null) return ;
        Post(root.left);
        Post(root.right);
        System.out.print(root.val+" ");
    }
    public static int height(Node root){
        if(root==null) return 0;
        if(root.left==null || root.right==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }
    public static void nthLevel(Node root,int n){
        if(root==null) return ;
        if(n==1){
            System.out.print(root.val+" ");
        }
        nthLevel(root.left,n-1);
        nthLevel(root.right,n-1);
    }
    public static void bfs(Node root){
        Queue<Node> q=new LinkedList<>();
        if(root!=null) q.add(root);
        while(q.size()>0){
            Node temp=q.peek();
            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
            System.out.print(temp.val+ " ");
            q.remove();
        }
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        Node a=new Node(2);
        Node b=new Node(3);
        root.left=a;
        root.right=b;
        Node c=new Node(4);
        Node d=new Node(5);
        a.left=c;
        a.right=d;
        Node e=new Node(6);
        Node f=new Node(7);
        b.left=e;
        b.right=f;
//        Pre(root);
//        System.out.println();
//        In(root);
//        System.out.println();
//        Post(root);
//        int level=height(root)+1;
//        System.out.println(level);
//        for(int i=1;i<=level;i++){
//            nthLevel(root,i);
//            System.out.println();
//        }
        // CODE FOR BSF
        bfs(root);
    }
}
