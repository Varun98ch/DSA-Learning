package Searching.interview_question;

public class floorofno {
    public static void main(String[] args) {
        int[] arr={2,3,4,6,8,9,10};
        int target=5;
        System.out.println(ceil(arr,target));
    }
    //return the index which is greater<=target
    //we are getting -1 automaticly as at last it will as end will be mid -1 (0-1) it will be -1
    static int ceil(int[] arr,int target){
        int start =0;
        int end=arr.length;
        while(start<end){
            int mid=start+(end-start)/2;
            if(target>arr[mid]){
                start=mid+1;
            }else if(target<arr[mid]){
                end=mid-1;
            }else{
                return mid;
            }
        }
        return end;
    }
}
