package recursion;

public class arraytraversal {
    public static void main(String[] args) {
        int arr[] ={1,2,3,4,5,6,7};
        int n=arr.length;
        rev(0,n,arr);
    }
    public static void rev(int i,int n,int[] arr){
        if(i==n) return;
        System.out.println(arr[i]);
        rev(i+1,n,arr);
    }
}
