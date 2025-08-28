package PiyushSirClass.class2;

import java.util.Arrays;

public class class2 {
    public static void main(String[] args) {
        int[] arr={1, 4, 45, 6, 10, 8};
        int target=18;
        Arrays.sort(arr);
        boolean ans=false;
        for(int i=0;i<arr.length;i++){

            int ele=target-arr[i];
            if(BS(arr,ele,i)==true){
                ans=true;
            }
        }
       if(ans==true){
           System.out.println(true);
       }else{
           System.out.println(false);
       }
    }
    static boolean BS(int[] arr,int ele,int start){
        int s=start+1;
        int e=arr.length-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==ele){
                return true;
            }else if(arr[mid]<ele){
                s=mid+1;
            }else{
                s=mid+1;
            }
        }
        return false;
    }
}
