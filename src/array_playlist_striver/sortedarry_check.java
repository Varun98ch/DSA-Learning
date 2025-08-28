package array_playlist_striver;

public class sortedarry_check {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        System.out.println(check(arr));
    }
    static boolean check(int[] arr){
        for(int i=1;i<=arr.length-1;i++){
            if(arr[i]>arr[i-1]){

            }else{
                return false;
            }
        }
        return true;
    }
}
