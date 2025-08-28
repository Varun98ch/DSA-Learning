package function.src;

import java.util.Arrays;

public class changevalues {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        change(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void change(int[] arr){
        arr[0]=99;  //if u make a change to a object via this ref variable , same object will be changed
    }
}
