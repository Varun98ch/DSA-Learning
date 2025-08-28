package recursion_playlist_kk.Subset_Sequence_StringQues;

import java.util.ArrayList;

public class sequence01 {
    public static void main(String[] args) {
        System.out.println(seqencc("","abc"));
    }
    static ArrayList<String> seqencc(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);   //this return a list that only contain like c/empty or a/empty
            return list;
        }
        char ch=up.charAt(0);
        ArrayList<String> left=seqencc(p,up.substring(1));
        ArrayList<String> right=seqencc(p+ch,up.substring(1));
        left.addAll(right);
        return left;
    }
}
