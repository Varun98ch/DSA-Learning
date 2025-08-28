package array_playlist_striver;

public class maxconsicutiveones {
    public static void main(String[] args) {
        int[] arr={1,1,1,0,0,1,0,1,1,1,1,0,1,1};
        int ans=ones(arr);
        System.out.println(ans);
    }
    static int ones(int[] arr){
        int count=0;
        int max=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                count=count+1;
                if(count>max){
                    max=count;
                }
            }
            else{
                count=0;
            }
        }
        return max;
    }
}
