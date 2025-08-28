package recursion;

public class count_and_say {
    public static void count(String s,String ans){
        int i=0;
        int j=0;
        int n=s.length();
        int len=0;
        while(j<n){
            if(s.charAt(i)==s.charAt(j)) {
                j++;
            }else{
                len=j-i;
                ans=ans+len;
                ans=ans+s.charAt(i);
                i=j;
            }
        }
    }
    public static void main(String[] args) {
        String s="332251";
        count(s,"");
    }
}
// on leetcode