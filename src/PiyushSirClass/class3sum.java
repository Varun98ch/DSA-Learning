package PiyushSirClass;

import java.util.ArrayList;
import java.util.Arrays;

public class class3sum {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        int[] list1={1,2,3,4,5};
        int res= Arrays.stream(list1).max().getAsInt();
        //int res= Arrays.stream().mapToInt(Integer::intValue).sum();
        System.out.println(res);
    }

}
