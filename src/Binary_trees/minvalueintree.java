package Binary_trees;

public class minvalueintree {
    public static class Node{
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val=val;
        }
    }
    public static int minval(Node root){
        if(root==null) return 0;
        if(root.left==null || root.right==null){
            return Integer.MAX_VALUE;
        }
        return Math.min(root.val,Math.min(minval(root.left),minval(root.right)));
    }
    public static int Product(Node root){
        if(root==null) return 1;
        return root.val*Product(root.left)*Product(root.right);
    }
    public static void main(String[] args) {
        Node root=new Node(2);
        Node a=new Node(4);
        Node b=new Node(10);
        root.left=a;
        root.right=b;
        Node c=new Node(6);
        Node d=new Node(5);
        a.left=c;
        a.right=d;
        Node e=new Node(11);
        b.left=e;
        System.out.println(minval(root));
        System.out.println(Product(root));
    }
}
