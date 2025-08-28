package recursion_playlist_kk.DeiceThrow_PhoneCombinationQuess;

import java.util.ArrayList;

public class revise {
    public static void main(String[] args) {
        int target=4;
       // find("",4);
        System.out.println(find1("",3,3));
    }
//    static void find(String s,int target){
//        if(target==0){
//            System.out.println(s);
//            return ;
//        }
//        for(int i=1;i<=6&&i<=target;i++){
//            find(s+i,target-i);
//        }
//    }
    static ArrayList<String> find1(String p,int r,int c){
        if(r==1 && c==1){
            ArrayList<String> ans=new ArrayList<>();
            ans.add(p);
            return ans;
        }
        ArrayList<String> list=new ArrayList<>();
        if(r>1&&c>1){
            list.addAll(find1(p+'D',r-1,c-1));
        }
        if(r>1){
            list.addAll(find1(p+'H',r-1,c));
        }
        if(c>1){
            list.addAll(find1(p+'H',r,c-1));
        }
        return list;
    }
}
