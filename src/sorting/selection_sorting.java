package sorting;

import java.lang.reflect.Array;
import java.util.Arrays;

//IN SELECTION SORTING WE HAVE TO FIND THE MINIMUM AND THEN PUT IT AT THE FIRST POSITION AS WE SWAP WITH THE OTHER NUMBER
public class selection_sorting {
    public static void main(String[] args) {
        int[] arr={23,45,12,5,65,63};
        select(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void select(int[] arr){
        for(int i=0;i<arr.length-2;i++){
            int min=i;
            for(int j=i;j<arr.length-1;j++){
                if(arr[j]<arr[min]){
                    min=j;
//                    here min is replaced by j
                }
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }
    }
}


