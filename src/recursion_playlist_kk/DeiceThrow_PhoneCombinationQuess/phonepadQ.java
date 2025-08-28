package recursion_playlist_kk.DeiceThrow_PhoneCombinationQuess;
import java.util.ArrayList;

//this is a phone
public class phonepadQ {
    public static void main(String[] args) {
        //pad("","12");
        //System.out.println(padarray("","12"));
        System.out.println(padarr("" , "12"));
    }
    static void pad(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        int digit = up.charAt(0) - '0';  //ths help to convert '2' to 2
        for(int i=(digit-1)*3 ;i<digit*3;i++){
            char ch = (char) ('a'+i);
            pad(p+ch,up.substring(1));
        }
    }
    //Therefore, subtracting '0' (which is 48) from any digit character gives the integer value of that digit. For example:
//
//'5' - '0' evaluates to 53 - 48, which equals 5.
//'3' - '0' evaluates to 51 - 48, which equals 3.

    static ArrayList<String> padarray(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        int digit=up.charAt(0)-'0';
        ArrayList<String> ans=new ArrayList<>();
        for(int i=(digit-1)*3;i<digit*3;i++){
            char ch=(char)('a'+i);
            ans.addAll(padarray(p+ch,up.substring(1)));
        }
        return ans;
    }

    static int padarr(String p,String up){
        if(up.isEmpty()){
            return 1;
        }
        int count=0;
        int digit = up.charAt(0) - '0';  //ths help to convert '2' to 2
        for(int i=(digit-1)*3 ;i<digit*3;i++){
            char ch = (char) ('a'+i);
            count =count+padarr(p+ch,up.substring(1));
        }
        return count;
    }
}



