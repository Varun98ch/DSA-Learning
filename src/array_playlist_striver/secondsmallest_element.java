package array_playlist_striver;

public class secondsmallest_element {
    public static void main(String[] args) {
        int[] arry={12,21,34,8,6,59,45};
        System.out.println(second(arry));
    }
    static int second(int[] arry){
        int smallest=arry[0];
        int Ssmall=Integer.MIN_VALUE;
        for(int i=1;i<=arry.length-1;i++){
            if(arry[i]<smallest){
                Ssmall=smallest;
                smallest=arry[i];
            }else if(arry[i]>smallest && arry[i]!=smallest){
                Ssmall=arry[i];
            }
        }
        return Ssmall;
    }
}
