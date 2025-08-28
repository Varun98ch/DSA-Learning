package Searching.interview_question;

import java.lang.reflect.Array;
import java.util.Arrays;

public class   first_last{
    public static void main(String[] args) {
        int[] arr={2,3,4,5,5,5,7,8,9};
        int target=10;
        int[] res=findindx(arr,target);
        System.out.println(Arrays.toString(res));
    }
    static int[] findindx(int[] arr,int target){
        int[] ans={-1,-1};
        int start=searchindx(arr,target,true);
        int end= searchindx(arr,target,false);
        ans[0]=start;
        ans[1]=end;
        return ans;
    }
    //this function will return the index value of target
    static int searchindx(int[] arr,int target,boolean findstartindex){
        int ans=-1;
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
             if(target<arr[mid]){
                 end=mid-1;
             }else if(target>arr[mid]){
                 start=mid+1;
             }else{
                 //potential ans found
                 ans=mid;
                 if(findstartindex){   //it is itself is a boolean than it is itself have the value of true
                     end=mid-1;       //for first occuesnce target ro be in left hand side as it can be same target elment in left so to check in left hen we need to check for end=mid-1
                 }else{
                     start=mid+1;    //ans for last occurence then we need to check for the start =mid+1 ans it is in the right hand side
                 }
            }
        }
        return ans;
    }
}