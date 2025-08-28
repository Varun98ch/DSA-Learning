package Heaps;

//public class convertBSTtoMAXHeap {
//
//}

//class Solution {
//    static int index;
//    public static void reverseinorder(Node root,ArrayList<Integer> arr){
//        if(root==null) return;
//        reverseinorder(root.right,arr);
//        arr.add(root.data);
//        reverseinorder(root.left,arr);
//    }
//    public static void preorderfill(Node root,ArrayList<Integer> arr){
//        if(root==null) return ;
//        root.data=arr.get(index++);
//        preorderfill(root.left,arr);
//        preorderfill(root.right,arr);
//    }
//    public static void convertToMaxHeapUtil(Node root) {
//        // code here
//        ArrayList<Integer> arr=new ArrayList<>();
//        reverseinorder(root,arr);
//        index=0;
//        preorderfill(root,arr);
//
//    }
//}