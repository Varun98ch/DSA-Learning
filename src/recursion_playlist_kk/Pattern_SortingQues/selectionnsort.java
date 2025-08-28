package recursion_playlist_kk.Pattern_SortingQues;

import java.util.Arrays;

public class selectionnsort {
    public static void main(String[] args) {
        int[] arr={4,3,5,6,2,7};
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void sort(int[] arr,int low,int hi){//0  5
        if(low>=hi){
            return ;
        }
        int start=low;
        int end=hi;
        int mid=start+(end-start)/2;
        while(start<=end){
            while(arr[start]<arr[mid]){
                start++;
            }
            while(arr[end]>arr[mid]){
                end--;
            }
            if(start<=end){
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;  //s=6
                end--;  //e=6  or 3
            }
        }
        sort(arr,low,end);
        sort(arr,start,hi);
    }
}
