package sorting;

import java.util.Arrays;
//take an element and put it to its correct position
public class insertion_sorting {
    public static void main(String[] args) {
        int[] arr={23,56,43,22,14,67};
        int n=arr.length;
        search(arr,n);
        System.out.println(Arrays.toString(arr));
    }
    static void search(int[] arr,int n){
        for(int i=0;i<n-1;i++){
            int j=i;
            while(j>0 && arr[j-1]>arr[j]){
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
                j--;
            }
        }
    }
}
