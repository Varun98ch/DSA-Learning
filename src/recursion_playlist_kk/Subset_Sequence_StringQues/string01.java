package recursion_playlist_kk.Subset_Sequence_StringQues;

public class string01 {
    public static void main(String[] args) {
        System.out.println(skip("varun"));

    }
    static String skip(String up){
        if(up.isEmpty()){
            return " ";
        }
        char ch=up.charAt(0);
        if(ch=='a'){
            return skip(up.substring(1));
        }else{
            return ch+skip(up.substring(1));
        }
    }
}
