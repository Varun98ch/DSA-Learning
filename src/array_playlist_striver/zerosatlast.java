package array_playlist_striver;

import java.util.ArrayList;
import java.util.Arrays;

public class zerosatlast {
    public static void main(String[] args) {
        int[] arr={1,2,0,40,5,6,0,7,11};
//        zero(arr);
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//
//here we go for 2 one
//        zero2(arr);
//        System.out.println(Arrays.toString(arr));

//        here we go for 3 type swap
        zeroswap(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void zero(int[] arr){
       ArrayList<Integer> temp=new ArrayList<>();
        int n=arr.length;
        int j=0;
        for(int i=0;i<n-1;i++){
            if(arr[i]!=0){
                temp.add(arr[i]);
            }
        }
        int nozero=temp.size();
        for (int i = 0; i < nozero; i++) {
            arr[i] = temp.get(i);
        }

        //fill rest of the cells with 0:
        for (int i = nozero; i < n; i++) {
            arr[i] = 0;
        }
    }
    static void zero2(int[] arr){
        int n=arr.length;
        int unseen=0;
        for(int i=0;i<n-1;i++){
            if(arr[i]!=0){
                arr[unseen]=arr[i];
                unseen++;
            }
        }
        while(unseen<arr.length){
            arr[unseen]=0;
            unseen++;
        }
    }
    static void zeroswap(int[] arr){
        int n=arr.length;
        int j=-1;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                j=i;
                break;
            }
        }
        if(j==-1){
            return ;
        }
        for(int i=j+1;i<n;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
    }
}
