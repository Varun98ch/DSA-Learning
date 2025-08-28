package Searching.interview_question;

public class infinitearray {
    public static void main(String[] args) {
        int[] arr={2,3,4,5,6,7,8,12,34,55,67,89,99};
        int target =7;
        System.out.println(ans(arr,target));

    }
    static int ans(int[] arr,int target){
        //first find the range
        // find start with a box of size 2
        int start=0;
        int end=1;
        //condition to the target to lie in the range
        while(target>arr[end]){
            int newstart=end+1;
            //double the box value
            //end=previous end +sizeofbox*2
            end=end+(end-start+1)*2;           //size of array
            start =newstart;
        } 
        return binarysearch(arr,target,start,end);
    }
    static int binarysearch(int[] arr,int target,int start,int end){
        while(start<=end) {
            int mid = start + (end - start) / 2;
            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
