package array_playlist_striver;

import java.lang.reflect.Array;
import java.util.Arrays;

public class intersectionoftwosortedarray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,7};
        int[] num={2,3,5,7,8};
        intersect(arr,num);
        System.out.println(Arrays.toString(arr));
    }
    static void intersect(int[] arr,int[] num){
        int i=0;
        int j=0;
        int n1=arr.length;
        int n2=num.length;
        int unseen=0;
        while(i<n1 &&j<n2){
            if(arr[i]<num[j]){
                i++;
            }else if(arr[i]>num[j]){
                j++;
            }else{
                arr[unseen]=arr[i];
                unseen++;
                i++;
                j++;
            }
        }
    }
}
