package array_playlist_striver;

import java.util.Arrays;

public class removeduplicate_inplacesortedarray {
    public static void main(String[] args) {
        int[] arr={1,1,2,2,3,3,4,4};
        int[] newarray=duplicate(arr);
        System.out.println(Arrays.toString(newarray));
    }
    static int[] duplicate(int[] arr){
        if(arr.length==0){
            return new int[0];
        }
        int unseen=1;
        for(int i=1;i<=arr.length-1;i++){
            if(arr[i]!=arr[i-1]){
                arr[unseen]=arr[i];
                unseen++;
            }
        }
        return Arrays.copyOf(arr,unseen);
    }
}

//class Solution {
//    public int removeDuplicates(int[] nums) {
//        int unseen=1;
//        if(nums.length==0){
//            return 0;
//        }
//        for(int i=1;i<nums.length;i++){
//            if(nums[i]!=nums[i-1]){
//                nums[unseen]=nums[i];
//                unseen++;
//            }
//        }
//        return unseen;
//    }
//
//}
