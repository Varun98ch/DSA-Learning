package Searching.interview_question;

public class   searchinmountain {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,2,1};
        int target=4;
        int ans =search(arr,target);
        System.out.println(ans);
    }

    static int search(int[] arr,int target){
        int peak=peakin(arr);
        int firsttry=orderagnostic(arr,target,0,peak);
        if(firsttry!=-1){
            return firsttry;
        }
        //try to search in second half
        return orderagnostic(arr,target,peak+1,arr.length-1);
    }
    static int peakin(int[] arr){
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end=mid;
            }else{
                start=mid+1;
            }
        }
        return start;
    }

    static int orderagnostic(int[] arr,int target,int start,int end){
        while(start<=end){
            int mid=start+(end-start)/2;
            boolean ischeck=arr[start]<arr[end];
            if(target==arr[mid]){
                return mid;
            }
            if(ischeck){
                if(target>arr[mid]){
                    start=mid+1;
                }else{
                    end=mid-1;
                }
            }else{
                if(target>arr[mid]){
                    end=mid-1;
                }else{
                    start=mid+1;
                }
            }
        }
        return -1;
    }
}
