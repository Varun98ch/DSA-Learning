package Binary_trees;

import java.util.Scanner;

public class printNthlevel {
    public static class Node{
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val=val;
        }
    }
    private static void printnthlevel(Node root,int level){
        if(root==null) return ;
        if(level==n) System.out.print(root.val+" ");
        printnthlevel(root.left,level+1);
        printnthlevel(root.right,level+1);
    }
    static int n;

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
        System.out.println("enter n:");
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        printnthlevel(root,0);
    }
}
