package recursion;

import java.util.Arrays;

public class reverse_array {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        rev(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void rev(int[] arr,int l,int r){
        if(l>=arr.length/2){
            return;
        }
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
        rev(arr,l+1,r-1);
    }
}
