package array_playlist_striver;

public class leftrotateanarraybyDplace {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        int D=3;
        shift(arr,D);
        for(int i=0;i<arr.length-1;i++){
            System.out.println(arr[i]+"");
        }
    }
    static void shift(int[] arr,int D){
        int n=arr.length;
        int[] temp=new int[D];
        if(n==0){
            return ;
        }
        D=D%n;  //it is used for if D=8 then it is one complete rotation and single rotate again
        if(D==0){
            return ;
        }

        for(int i=0;i<D;i++){
            temp[i]=arr[i];
        }

        for(int i=D;i<n;i++){
            arr[i-D]=arr[i];
        }

        for(int i=n-D;i<n;i++){
            arr[i]=temp[i-(n-D)];
        }

    }
}
