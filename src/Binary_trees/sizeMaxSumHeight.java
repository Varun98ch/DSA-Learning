package Binary_trees;

public class sizeMaxSumHeight {
    public static class Node{
        int val;
        Node left;
        Node right;
        public Node(int val){
            this.val=val;
        }
    }
    public static void Preorder(Node root){
        if(root==null) return ;
        System.out.print(root.val +" -> ");
        Preorder(root.left);
        Preorder(root.right);
    }
    public static int size(Node root){
        if(root==null) return 0;
        return 1+size(root.left)+size(root.right);
    }
    public static int sum(Node root){
        if(root==null) return 0;
        return root.val+sum(root.left)+sum(root.right);
    }
    public static int maxvalue(Node root){
        if(root==null) return Integer.MIN_VALUE;
        return Math.max(root.val,Math.max(maxvalue(root.left),maxvalue(root.right)));
    }
    public static int height(Node root){
        if(root==null) return 0;
        if(root.left==null || root.right==null) return 0;  // it is a leaf node
        return 1+Math.max(height(root.left),height(root.right));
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
        Preorder(root);
        System.out.println();
        System.out.println(size(root));
        System.out.println(sum(root));
        System.out.println(maxvalue(root));
        System.out.println(height(root));
    }

}
