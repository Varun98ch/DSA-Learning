package array_playlist_striver;

import java.util.ArrayList;
import java.util.Arrays;

public class unionoftwosortedarrays {
    public static void main(String[] args) {
        int[] arr1={1,2,3,4,4,5,5,6};
        int[] arr2={2,3,6,7,7,8};
        System.out.println(union(arr1,arr2));
    }
    static ArrayList<Integer> union(int[] arr1,int[] arr2){
        int i=0;
        int j=0;
        int n=arr1.length;
        int m=arr2.length;
        ArrayList<Integer> temp=new ArrayList<>();
        while(i<n && j<m){
            if(arr1[i]<arr2[j]){
                temp.add(arr1[i]);
                i++;
            }else if(arr1[i]>arr2[j]){
                temp.add(arr2[j]);
                j++;
            }else{
                temp.add(arr1[i]);
                i++;
                j++;
            }
        }
        while(i<n){
            temp.add(arr1[i]);
            i++;
        }
        while(j<m){
            temp.add(arr2[j]);
            j++;
        }
        return temp;
    }
}


//for duplicate array in array
//public class UnionSortedArrays {
//    public static List<Integer> unionSortedArrays(int[] arr1, int[] arr2) {
//        int i = 0, j = 0;
//        List<Integer> unionArr = new ArrayList<>();
//
//        while (i < arr1.length && j < arr2.length) {
//            // Skip duplicates in arr1
//            while (i > 0 && i < arr1.length && arr1[i] == arr1[i - 1]) {
//                i++;
//            }
//            // Skip duplicates in arr2
//            while (j > 0 && j < arr2.length && arr2[j] == arr2[j - 1]) {
//                j++;
//            }
//
//            if (i < arr1.length && j < arr2.length) {
//                if (arr1[i] < arr2[j]) {
//                    unionArr.add(arr1[i]);
//                    i++;
//                } else if (arr1[i] > arr2[j]) {
//                    unionArr.add(arr2[j]);
//                    j++;
//                } else {
//                    unionArr.add(arr1[i]);
//                    i++;
//                    j++;
//                }
//            }
//        }
//
//        // Add remaining elements of arr1
//        while (i < arr1.length) {
//            // Skip duplicates in arr1
//            while (i > 0 && i < arr1.length && arr1[i] == arr1[i - 1]) {
//                i++;
//            }
//            if (i < arr1.length) {
//                unionArr.add(arr1[i]);
//                i++;
//            }
//        }
//
//        // Add remaining elements of arr2
//        while (j < arr2.length) {
//            // Skip duplicates in arr2
//            while (j > 0 && j < arr2.length && arr2[j] == arr2[j - 1]) {
//                j++;
//            }
//            if (j < arr2.length) {
//                unionArr.add(arr2[j]);
//                j++;
//            }
//        }
//
//        return unionArr;
//    }