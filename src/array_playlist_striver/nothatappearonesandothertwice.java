package array_playlist_striver;

public class nothatappearonesandothertwice {
    public static void main(String[] args) {
        int[] arr={1,1,2,2,3,4,4,5,5};
        int ans=occur(arr);
        System.out.println(ans);
    }
    static int occur(int[] arr){
        for(int i=0;i<arr.length;i++){
            int num=arr[i];
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(num==arr[j]){
                    count=count+1;
                }
            }
            if(count==1){
                return num;
            }
        }
        return -1;
    }

}
