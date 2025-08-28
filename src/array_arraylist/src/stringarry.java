package array_arraylist.src;

import java.util.Arrays;
import java.util.Scanner;

public class stringarry {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String[] name= new String[5];
        System.out.print("enter elements");
        for(int i=0;i<name.length;i++){
            name[i]=in.next();
        }
        System.out.println(Arrays.toString(name));
    }
}
