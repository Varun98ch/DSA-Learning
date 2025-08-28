package PiyushSirClass;

import java.util.ArrayList;

public class class3 {
    public static void main(String[] args) {
        ArrayList<Integer> arr_List=new ArrayList<>();
        arr_List.add(2);
        arr_List.add(4);
        arr_List.add(8);
        arr_List.add(16);

        for (Integer elem : arr_List) {//for each loop
            System.out.print(elem+" ");
        }
        System.out.println();
        arr_List.forEach((x)->{System.out.print(x+" ");});//lambda function or forEach function
        System.out.println();
        arr_List.forEach(y->System.out.print(y+" "));//same as above
        System.out.println();
        arr_List.forEach(System.out::print);//
        System.out.println();
        arr_List.stream().forEach(System.out::print);

    }
}
