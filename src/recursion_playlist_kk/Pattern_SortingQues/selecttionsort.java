package recursion_playlist_kk.Pattern_SortingQues;

import java.util.ArrayList;
import java.util.Arrays;

public class selecttionsort {
    public static void main(String[] args) {
        int[] arr={4,5,3,2,1};
        select(arr,arr.length,0,0);
        System.out.println(Arrays.toString(arr));
    }
    static void select(int[] arr,int row ,int col,int max){
        if(row==0){
            return ;
        }
        if(row>col){
            if(arr[col]>arr[max]){
                select(arr,row,col+1,col);
            }
            else{
                select(arr,row,col+1,max);
            }
        }
        else{
            int temp=arr[max];
            arr[max]=arr[row-1];
            arr[row-1]=temp;
            select(arr,row-1,0,0);
        }
    }
}
