package array_playlist_striver;

public class linearsrch {
    public static void main(String[] args) {
        int[] arr={2,3,5,12,43,56,78,9};
        int nums=12;
        System.out.println(ls(arr,nums));
    }
    static int ls(int[] arr,int nums){
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==nums){
                return i;
            }
        }
        return -1;
    }
}
