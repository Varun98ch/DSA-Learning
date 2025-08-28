package recursion_playlist_kk.ArrayQues;

public class checkforsortedarray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int index=0;
        System.out.println(sorted(arr,index));
    }
    static boolean sorted(int[] arr,int index){
        if(index==arr.length-1){
            return true;
        }
        return arr[index]<arr[index+1] && sorted(arr,index+1);
    }
}
