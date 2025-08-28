package array_playlist_striver;

public class secondlargest_element {
    public static void main(String[] args) {
        int[] arry={23,4,12,56,78,98};
        System.out.println(second(arry));
    }
    static int second(int[] arr){
        int largest=arr[0];
        int Slarge=-1;
        for(int i=1;i<=arr.length-1;i++){
            if(arr[i]>largest){
                Slarge=largest;
                largest=arr[i];
            }else if(arr[i]<largest && arr[i]!=Slarge){
                Slarge=arr[i];
            }
        }
        return Slarge;
    }
}
