package recursion;

public class skipchar {
    public static void main(String[] args) {
        String s="ragva garg";
        int n=s.length();
        rev(0,n,"",s);
    }
    public static void rev(int i,int n,String ans,String s){
        if(i==n){
            System.out.println(ans);
            return;
        }
        if(s.charAt(i)!='a'){
            ans=ans+s.charAt(i);
        }
        rev(i+1,n,ans,s);
    }
}
