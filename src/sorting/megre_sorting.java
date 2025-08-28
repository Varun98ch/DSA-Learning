//package sorting;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Scanner;
//
//public class megre_sorting {
//
//    public static void main(String[] args) {
//        int[] arr={3,2,4,1,3};
//        int n=5;
//        mergesort(arr,0,n);
//        System.out.println("sorted arr");
//        for (int i = 0; i < arr.length; i++)
//            System.out.print(arr[i] + " ");
//        System.out.println();
//    }
//    static void mergesort(int[] arr,int low,int high){
//        if(low>=high){
//            return ;
//        }
//        int mid=(low+high)/2;
//        mergesort(arr,low,mid);
//        mergesort(arr,mid+1,high);
//        merge(arr,low,mid,high);
//    }
//    static void merge(int[] arr,int low,int mid,int high){
//        ArrayList<Integer> temp=new ArrayList<>();
//        int left=low;
//        int right=mid+1;
//        while(left<=mid && right<=high){
//            if(arr[left]<=arr[right]){
//                temp.add(arr[left]);
//                left++;
//            }else{
//                temp.add(arr[right]);
//                right++;
//            }
//        }
//        while(left<=mid){
//            temp.add(arr[left]);
//            left++;
//        }
//        while(right<=high){
//            temp.add(arr[right]);
//            right++;
//        }
//
//        for(int i=low;i<=high;i++){
//           arr[i]=temp.get(i-low);
//        }
//    }
//
//}


//package sorting;
//
//import java.util.Arrays;
//
//public class megre_sorting{
//    public static void main(String[] args) {
//        int[] arr = {12,343,1,3445,13};
//        arr = sort(arr);
//        System.out.println(Arrays.toString(arr));
//    }
//    static int[] sort(int[] arr){
//        if (arr.length == 1){
//            return arr;
//        }
//        int m = arr.length/2;
//
//        int[] left = sort(Arrays.copyOfRange(arr,0,m));
//        int[] right = sort(Arrays.copyOfRange(arr,m,arr.length));
////Arrays.copyOfRange(arr, 0, m):
////
////This method creates a new array containing the elements from the original array arr starting from index 0 (inclusive) to index m (exclusive)
//        return merge(left,right);
//    }
//
//    private static int[] merge(int[] first, int[] second) {
//        int[] mix = new int[first.length+second.length];
//
//        int i=0,j=0,k=0;
//
//        while (i < first.length && j < second.length){
//            if (first[i] < second[j]){
//                mix[k] = first[i];
//                i++;
//            }
//            else{
//                mix[k] = second[j];
//                j++;
//            }
//            k++;
//        }
//
//        while (i < first.length){
//            mix[k] = first[i];
//            k++;
//            i++;
//        }
//        while (j < second.length){
//            mix[k] = second[j];
//            k++;
//            j++;
//        }
//        return mix;
//    }
//}


import java.util.Arrays;

public class megre_sorting {
    public static void main(String[] args) {
        int[] arr={123,34,56,12,9,89};
        arr=sort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static int[] sort(int[] arr){
        if(arr.length==1){
            return arr;
        }
        int mid=arr.length/2;
        int[] rigth=sort(Arrays.copyOfRange(arr,0,mid));
        int[] left=sort(Arrays.copyOfRange(arr,mid,arr.length));
        return merge(left,rigth);
    }
    private static int[] merge(int[] first,int[] second){
        int[] mix=new int[first.length+second.length];
        int i=0,j=0,k=0;
        while(i<first.length && j<second.length){
            if(first[i]<second[j]){
                mix[k]=first[i];
                i++;
            }else{
                mix[k]=second[j];
                j++;
            }
            k++;
        }
        while(i<first.length){
            mix[k]=first[i];
            i++;
            k++;
        }
        while(j<second.length){
            mix[k]=second[j];
            j++;
            k++;
        }
        return mix;
    }
}












