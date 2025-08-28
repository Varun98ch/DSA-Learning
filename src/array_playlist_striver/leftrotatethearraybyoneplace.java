package array_playlist_striver;

import java.util.Arrays;

public class leftrotatethearraybyoneplace {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        left(arr);
        for(int i=0;i<=arr.length-1;i++){
            System.out.println(arr[i]+" ");
        }
    }
    static void left(int[] arr){
        int n=arr.length;//n=5
        int temp=arr[0];
        for(int i=1;i<=n-1;i++){
            arr[i-1]=arr[i];
        }
        arr[n-1]=temp;

    }
}
