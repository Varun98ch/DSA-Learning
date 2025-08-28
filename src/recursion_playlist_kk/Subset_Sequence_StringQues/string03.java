package recursion_playlist_kk.Subset_Sequence_StringQues;

public class string03 {
    public static void main(String[] args) {
        System.out.println(skipappnotapple("varunappcanapplechauhan"));
    }
    static String skipappnotapple(String up){
        if(up.isEmpty()){
            return " ";
        }
        char ch=up.charAt(0);
        if(up.startsWith("app") && !up.startsWith("apple")){
            return skipappnotapple(up.substring(3));
        }else{
            return ch+skipappnotapple(up.substring(1));
        }
    }
}
