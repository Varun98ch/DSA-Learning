package recursion_playlist_kk.ArrayQues;

import java.util.ArrayList;
import java.util.Arrays;

public class linearsrchandarraylistconcept {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,4,598,65,4,9,8};
        int target=4;
        int index =0;
       // System.out.println(ls(arr,target,index));

//        findall(arr,target,index);
//        System.out.println(list);
//
//        ArrayList<Integer> ans=findallindex(arr,4,0,new ArrayList<>());
//        System.out.println(ans);

        //or we can also initialize the list above the function call
//        ArrayList<Integer> list=new ArrayList<>();
//        ArrayList<Integer> ans=findallindex(arr,4,0,list);
//        System.out.println(ans);


        ArrayList<Integer> list=new ArrayList<>();
        ArrayList<Integer> ans=findall2(arr,4,0);
        System.out.println(ans);
    }
    static int ls(int[] arr,int target,int index){
        if(index==arr.length){
            return -1;
        }
        if(arr[index]==target){
            return index;
        }
        return ls(arr,target,index+1);
    }
    static ArrayList<Integer> list=new ArrayList<>();
    static void findall(int[] arr,int target,int index){
        if(index==arr.length){
            return ;
        }
        if(arr[index]==target){
            list.add(index);
        }
        findall(arr,target,index+1);
    }

    static ArrayList<Integer> findallindex(int[] arr,int target,int index,ArrayList<Integer> list){
        if(index==arr.length){
            return list ;
        }
        if(arr[index]==target){
            list.add(index);
        }
        return findallindex(arr,target,index+1,list);
    }

    static ArrayList<Integer> findall2(int[] arr,int target,int index){
        ArrayList<Integer> list=new ArrayList<>();
        if(index==arr.length){
            return list;
        }
        //this will contain ans from function call
        if(arr[index]==target){
            list.add(index);
        }
        ArrayList<Integer> ansfrombelowcalls=findall2(arr,target,index+1);
        list.addAll(ansfrombelowcalls);
        return list;
    }
}
