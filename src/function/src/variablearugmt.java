package function.src;

import java.util.Arrays;
//VARIABLE LENGTH ARGUMENT
public class variablearugmt {
    public static void main(String[] args) {
        fun(2,3,4,5,6,7);
        fun2(2,3,"barun","chauhan");
    }

    static void fun2(int a,int b,String...v){
       // System.out.println(Arrays.toString());
    }
    static void fun(int ...v){   // arr of int,string,char..

        System.out.println(Arrays.toString(v));
    }
}
