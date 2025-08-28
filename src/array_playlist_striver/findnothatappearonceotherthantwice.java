package array_playlist_striver;

public class findnothatappearonceotherthantwice {
    public static void main(String[] args) {
        int[] arr={2,2,3,3,4,4,5,5,6};
        System.out.println(once(arr));
    }
    static int once(int[] arr){
        int XOR=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            XOR=XOR^arr[i];
        }
        return XOR;
    }
}
