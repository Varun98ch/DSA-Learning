package recursion_playlist_kk.Subset_Sequence_StringQues;

public class string02 {
    public static void main(String[] args) {
        //removing string
        System.out.println(skipapple("karanapplevarun"));
    }
    static String skipapple(String up){
        if(up.isEmpty()){
            return " ";
        }
        char ch=up.charAt(0);
        if(up.startsWith("apple")){
            return skipapple(up.substring(5));
        }else{
            return ch+skipapple(up.substring(1));
        }
    }
}
