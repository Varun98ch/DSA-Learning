//package Searching.binary;
//////for if arr is sorted but we do not know that it is inc or dec
//public class orderagnostic {
//    public static void main(String[] args) {
//        int[] arr={-45,-22,-11,0,1,3,5,6,7,67,89,99,100};
//        int target=3;
//        int ans=ordagnos(arr,target);
//        System.out.println(ans);
//    }
//    static int ordagnos(int[] arr,int target) {
//        int start = 0;
//        int end = arr.length-1;
//        boolean isASorDC;
//       // boolean isASorDC=arr[start] < arr[end];
//        boolean isaccending = arr[start] < arr[end];
////        if (isASorDC) {
////            isASorDC = true;
////        } else {
////            isASorDC = false;
////        }
//        while (start <= end) {
//            int mid = start + (end - start) / 2;
//            if(arr[mid]==target){
//                return mid;
//            }
//            if(isASorDC){
//                if(target<arr[mid]){
//                    end=mid-1;
//                }else{
//                    start=mid+1;
//                }
//            }else{
//                if(target>arr[mid]){
//                    end=mid-1;
//                }else{
//                    start=mid+1;
//                }
//            }
//        }
//    return -1;
//    }
//}
//
//public class orderagnostic {
//    public static void main(String[] args) {
//        int[] arr = {100,99,87,76,65,43,0,-9,-8};
//        int target = 76;
//        int c3 = serachin(arr, target);
//        System.out.println(c3);
//    }
//
//    static int serachin(int[] arr, int target) {
//        int start = 0;
//        int end = arr.length - 1;
//        boolean isacending = arr[start] < arr[end];
//        while (start <= end) {
//            int mid = start + (end - start) / 2;
//            if(arr[mid]==target){
//                return mid;
//            }
//            if (isacending) {
//                if (target > arr[mid]){
//                    start = mid + 1;
//                }else{
//                        end = mid - 1;
//                }
//            }else{
//                if (target > arr[mid]) {
//                    end = mid - 1;
//                } else {
//                    start = mid + 1;
//                }
//
//            }
//        }
//        return -1;
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
//
//









