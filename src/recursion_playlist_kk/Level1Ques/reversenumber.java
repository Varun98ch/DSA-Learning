package recursion_playlist_kk.Level1Ques;

public class reversenumber {
    public static void main(String[] args) {
        rev(5287);
        System.out.println(output);

    }
    static int output=0;
    static void rev(int n){
        if(n==0){
            return;
        }
        int rem=n%10;
        n=n/10;
        output=output*10 +rem;
        rev(n);
    }
}
