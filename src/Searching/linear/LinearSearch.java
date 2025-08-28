//package Searching.linear;
//
//public class LinearSearch {
//    public static void main(String[] args) {
//        // searching in the array: return the index if item found
//        //otherwise if item not found return -1
//        int[] arr = {1, 2, 3, 4, 7,158, 45, 22, 51};
//        int target = 158;
//        int c1 = linearsearch(arr, target);
//        int c2 = linearsearch(arr, target);
//        System.out.println(c1);
//        System.out.println(c2);
//
//    }

//    static int linearsearch(int[] arr, int target) {
//        if (arr.length == 0) {
//            return -1;
//        }
//        //run a for loop
//        for (int i = 0; i < arr.length; i++) {
//            //int element=arr[i];
//            if (arr[i] == target) {
//                return i;
//            }
//
//        }
//        //this line will execute if none of the return ststement above have executed
//        return -1;
//    }
//    static int linearsearch2(int[] arr, int target) {
//        if (arr.length == 0) {
//            return -1;
//        }
//        //run a for loop
//        for (int i = 0; i < arr.length; i++) {
//            //int element=arr[i];
//            if (arr[i] == target) {
//                return arr[i];
//            }
//
//        }
//        //this line will execute if none of the return ststement above have executed
//        return -1;
//    }
//}

