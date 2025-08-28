package recursion;

import java.util.ArrayList;

public class subset {
    static ArrayList<String> res=new ArrayList<>();
    public static void subset2(int indx,String s,String ans){
        if(indx==s.length()){
            res.add(ans);
            return ;
        }
        char ch=s.charAt(indx);
        subset2(indx+1,s,ans+ch); //take
        subset2(indx+1,s,ans); //not take
    }
    public static void subset3(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        subset3(p+ch,up.substring(1));
        subset3(p,up.substring(1));
    }
    public static void subset1(int indx,String s,String ans){
        if(indx==s.length()){
            System.out.println(ans);
            return;
        }
        char ch=s.charAt(indx);
        subset1(indx+1,s,ans+ch); //take
        subset1(indx+1,s,ans); //not take
    }
    public static void main(String[] args) {
        String s = "abc";
        //subset1(0, s, "");
        subset2(0,s,"");
        System.out.println(res);
        subset3("",s);
    }
}
