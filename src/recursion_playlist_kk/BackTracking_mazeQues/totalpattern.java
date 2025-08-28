package recursion_playlist_kk.BackTracking_mazeQues;

import java.util.ArrayList;

public class   totalpattern {
    public static void main(String[] args) {
        pattern("" ,3,3);
//        System.out.println(patternarr("",3,3));
    }
    static void pattern(String p,int r,int c){
        if(r==1 && c==1){
            System.out.println(p);
            return ;
        }
        if(r>1){
            pattern(p+'D',r-1,c);
        }
        if(c>1){
            pattern(p+'R',r,c-1);
        }
    }

    static ArrayList<String> patternarr(String p,int r,int c){
        if(r==1 && c==1){
            ArrayList<String> ans=new ArrayList<>();
            ans.add(p);
            return ans;
        }
        ArrayList<String> list=new ArrayList<>();
        if(r>1){
            list.addAll(patternarr(p+'D',r-1,c));
        }
        if(c>1){
            list.addAll(patternarr(p+'R',r,c-1));
        }
        return list;
    }
}
