package Searching.linear;

import java.util.Scanner;

public class searchinrange {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int[] arr={1,2,3,4,5,6,7};
        int target=5;
        System.out.println("enter start and end");
        int start=in.nextInt();
        int end=in.nextInt();
        System.out.println(searchrange(arr,target,start,end+1));
    }
    static int searchrange(int[] arr,int target,int start,int end){
        if(arr.length==0){
            return -1;
        }
        for(int i=start;i<=end;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}
