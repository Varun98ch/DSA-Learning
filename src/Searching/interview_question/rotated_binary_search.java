package Searching.interview_question;

public class rotated_binary_search {
    //IT IS DONE IN THREE METHODS
    public static void main(String[] args) {
        int[] arr={4,5,6,7,0,1,2};
        int target=5;
        System.out.println(findpivot(arr));
    }
//this will not cover duplicate values
    static int search(int[] nums,int target){
        int pivot=findpivot(nums);

        //if you did not find a pivot , it means the array is not rotated
        if(pivot== -1){
            //just do binary search
            return binarysearch(nums,target,0,nums.length-1);
        }
        //if pivot is found you have found 2 asc sorted arr
        if(nums[pivot] == target){
            return pivot;
        }
        if(target >= nums[0]){
            return binarysearch(nums,target,0,pivot-1);
        }
        return binarysearch(nums,target,pivot+1,nums.length-1);
    }
    static int binarysearch(int[] arr,int target,int start,int end){
        while(start<=end) {
            int mid = start + (end - start) / 2;
            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                //ans found at mid
                return mid;
            }
        }
        return -1;
    }
    static int findpivot(int[] arr){
        int start=0;
        int end=arr.length-1;
        while(start<end){
            //4 case here
            int mid=start+(end-start)/2;
            if(mid < end && arr[mid]>arr[mid+1]){ //bc if last element is mid then we can find for mid+1
                return mid;
            }
            if(arr[mid]<arr[mid-1]) {
                return mid - 1;
            }
            if(arr[mid]<=arr[start]){
                return start;
            }else{                   //start is less than middle so it means that it is sorted arr greater no will lie on righrt and if this mid is the pivot it could be caugth in upper case so mostly greater no will lie after the mid
                // so now we are searching for the second part of the arr so
                start =mid +1;

            }
        }
        return -1;
    }
}
