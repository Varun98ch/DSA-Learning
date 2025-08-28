package array_arraylist.src;

import java.util.Arrays;
import java.util.Scanner;

public class passinginfunction {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arrys= {2,3,4,5,6};
        System.out.print(Arrays.toString(arrys));
        arr(arrys);
        System.out.print(Arrays.toString(arrys));
    }
    static void arr(int[] arr){

        arr[0]=99;
    }
}
