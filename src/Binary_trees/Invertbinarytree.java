package Binary_trees;

public class Invertbinarytree {
    public static class Node{
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val=val;
        }
    }
    public static void display(Node root){
        if(root==null) return;
        System.out.print(root.val+"->");
        if(root.left!=null) System.out.print(root.left.val+" ");
        if(root.right!=null) System.out.print(root.right.val+" ");
        System.out.println();
        display(root.left);
        display(root.right);
    }
    public static void invertdisplthisisrecursivetype(Node root){
        if(root==null) return ;
        if(root.left==null && root.right==null) return;
        Node temp=root.left;
        root.left=root.right;
        root.right=temp;
        invertdisplthisisrecursivetype(root.left);
        invertdisplthisisrecursivetype(root.right);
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
       // display(root);
        invertdisplthisisrecursivetype(root);
        display(root);
    }
}
