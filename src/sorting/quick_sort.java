package sorting;

import java.util.Arrays;

public class quick_sort {
    public static void main(String[] args) {
        int[] arr={5,4,6,7,3,2,9};
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
//        Arrays.sort();  it to quick sort

    }
    static void sort(int[] num,int low ,int high){
        //also a resion why if its already sorted it will not swap
        if(low>=high){
            return ;
        }
        int start=low;
        int end=high;
        int mid=start+(end-start)/2;    //pivot element
        int pivot=num[mid];
        while(start<=end){
            while(num[start]<pivot){
                start++;
            }
            while(num[end]>pivot){
                end--;
            }
            if(start<=end){
                int temp=num[start];
                num[start]=num[end];
                num[end]=temp;
                start++;
                end--;
            }
        }
        //now mypivot is at correct index , please sort two halves now
        sort(num,low,end);
        sort(num,start,high);
    }
}
