package recursion_playlist_kk.DeiceThrow_PhoneCombinationQuess;

import java.util.ArrayList;

public class sumofdice {
    public static void main(String[] args) {
        //dice("",4);
       // System.out.println(dicearr("" , 4));
        diceFace("", 6,8);
    }
    static void dice(String p,int target){
        if(target==0){
            System.out.println(p);
            return ;
        }
        for(int i=1;i<=6 && i<=target;i++){
            dice(p+i,target-i);
        }
    }

    static ArrayList<String> dicearr(String p,int target){
        if(target==0){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list=new ArrayList<>();
        for(int i=1;i<=6 && i<=target;i++){
            list.addAll(dicearr(p+i,target-i));
        }
        return list;
    }

    static void diceFace(String p,int target,int Face){
        if(target==0){
            System.out.println(p);
            return ;
        }
        for(int i=1;i<= Face && i<=target;i++){
            diceFace(p+i,target-i,Face);
        }
    }
}
