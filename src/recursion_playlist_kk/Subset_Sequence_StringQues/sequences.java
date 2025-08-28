package recursion_playlist_kk.Subset_Sequence_StringQues;

public class sequences {
    public static void main(String[] args) {
        sequnc("","abc");
    }
    static void sequnc(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return ;
        }
        char ch=up.charAt(0);
        //here p is empty as it is given by the input
        sequnc(ch+p,up.substring(1));
        sequnc(p,up.substring(1));
    }
}
