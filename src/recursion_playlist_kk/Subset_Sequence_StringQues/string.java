package recursion_playlist_kk.Subset_Sequence_StringQues;

public class string {
    public static void main(String[] args) {
        skip("","baccdah");
    }

    //p is prossed and up is unprosed
    static void skip(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return ;
        }
        char ch=up.charAt(0);

        if(ch=='a'){
            skip(p,up.substring(1));
            //here p is not change as we do not need to add a but move to next char so we have added 1 in up to remove the first char
        }else{
            skip(p+ch,up.substring(1));
        }
    }
}
