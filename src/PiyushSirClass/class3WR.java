package PiyushSirClass;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class class3WR {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(21);
        list.add(45);
        list.add(55);
        list.add(90);
       // list.forEach((x)->{if(x%2==0){System.out.println(x);}});
        ArrayList<Integer> arr1=new ArrayList<>();
//        for(Integer ele:arr1){
//            if(ele%2==0){
//                arr1.add(ele);
//            }
//        }
//        System.out.println(arr1);
        //stream execute behiend the sence work on lazy propogation
//        Key Concepts:
//        Stream Pipeline: Consists of three steps:
//        Source (where data comes from, e.g., ArrayList).
//                Intermediate Operations (such as filter(), map(), etc.).  //take input as stream and give output as stream
//                Terminal Operations (such as collect(), forEach(), etc.).
//                Immutable: Stream operations don’t modify the original data.
        List<Integer> res1=list.stream().filter(x->x%2==0).collect(Collectors.toList());
        System.out.println(res1);
    }
}
