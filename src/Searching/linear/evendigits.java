package Searching.linear;

public class evendigits {
    public static void main(String[] args) {
        int[] arr={12,4,56,6,7754,98,5};
        System.out.println(evendigits(arr));
    }
    static int evendigits(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            int n=arr[i];
            int count=0;
            while(n!=0){
                int rem=n%10;
                n=n/10;
                count=count+1;
            }
            if(count%2==0){
                sum=sum+1;
            }
        }
        return sum;
    }
}
//no of nos that have even no of digits