package recursion_playlist_kk.Level1Ques;

public class sumofdigits {
    public static void main(String[] args) {
        int ans=digitdifff(132);
        System.out.println(ans);
    }
    static int digit(int n){
        if(n==0){
            return 0;
        }
        int rem=n%10;
        n=n/10;
        return rem+digit(n);
    }
    static int digitdifff(int n){
        if(n==0) {
            return 0;
        }
        return (n%10)+digit(n/10);
    }
}
