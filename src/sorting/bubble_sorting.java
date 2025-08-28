//package sorting;
//
//import java.util.Arrays;
//
//public class bubble_sorting {
//    public static void main(String[] args) {
//        int[] arr={3,4,5,2,1};
//        bubble(arr);
//        System.out.println(Arrays.toString(arr));
//    }
//
//    static void bubble(int[] arr){
//        boolean swapped;
////        i for the ever pass
//        for(int i=0;i<arr.length;i++){
//            swapped=false;
////            j is for ever step
//            for(int j=1;j<arr.length-i;j++){
//                if(arr[j-1]>arr[j]){
//                    int temp=arr[j-1];
//                    arr[j-1]=arr[j];
//                    arr[j]=temp;
//                    swapped=true;
//                }
//            }
//            if (!swapped) {
//
//                break;
//            }
//        }
//    }
//}

import java.util.Arrays;

public class bubble_sorting {
    public static void main(String[] args) {
        int[] arr={12,34,32,56,76,32};
        bubble(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void bubble(int[] arr){
        for(int i=arr.length-1;i>=1;i--){
            int swaphappen=0;
            for(int j=0;j<=i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swaphappen=1;
                }
            }
            if(swaphappen==0){
                break;
            }
        }
    }
}
























