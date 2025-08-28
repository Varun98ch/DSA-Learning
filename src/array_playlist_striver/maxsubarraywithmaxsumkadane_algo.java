package array_playlist_striver;

import java.util.Arrays;

public class maxsubarraywithmaxsumkadane_algo {
    public static void main(String[] args) {
        int[] arr={-2,1,-3,4,-1,2,1,-5,4};
        int maxi=arr[0];
        int sum=0;
        int start=-1;
        int end=-1;
        int ansstart=-1;
        int ansend=-1;
        for(int i=0;i<arr.length;i++){
            if(sum==0){
                start=i;
            }
            sum=sum+arr[i];
            if(sum>maxi){
                maxi=sum;
                ansstart=start;
                ansend=i;
            }
            if(sum<0){
                sum=0;
            }
        }
        int rang=ansend-ansstart+1;
        int[] num=new int[rang];
        for(int i=ansstart;i<rang;i++){
            num[i]=arr[i];
        }
        System.out.println(Arrays.toString(num));
    }
}
//this is not right