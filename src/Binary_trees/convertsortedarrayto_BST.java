package Binary_trees;

//public class convertsortedarrayto_BST {
//}
//class Solution {
//    public TreeNode convert(int[] arr,int lo,int hig){
//        if(lo>hig) return null;
//        int mid=(lo+hig)/2;
//        TreeNode root=new TreeNode(arr[mid]);
//        root.left=convert(arr,lo,mid-1);
//        root.right=convert(arr,mid+1,hig);
//        return root;
//    }
//    public TreeNode sortedArrayToBST(int[] nums) {
//        int n=nums.length;
//        return convert(nums,0,n-1);
//    }
//}