package Binary_trees;

import java.util.LinkedList;
import java.util.Queue;

public class bfdqueuePair {
    public static class Node{
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val=val;
        }
    }
    public static class Pair{
        Node node;
        int level;
        Pair(Node node,int level){
            this.node=node;
            this.level=level;
        }
    }
    public static void bfsPair(Node root){
        int prevlevel=0;
        Queue<Pair> q=new LinkedList<>();
        if(root==null) return;
//        Pair p=new Pair(root,0);
        if(root!=null) q.add(new Pair(root,0));
        while(q.size()>0){
            Pair front=q.remove();
            Node temp=front.node;
            int lvl=front.level;
            if(prevlevel!=lvl){
                System.out.println();
                prevlevel++;
            }
            System.out.print(temp.val+" ");
            if(temp.left!=null) q.add(new Pair(temp.left,lvl+1));
            if(temp.right!=null) q.add(new Pair(temp.right,lvl+1));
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
        System.out.println("bfspair");
        bfsPair(root);
    }
}
