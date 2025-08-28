package recursion;

public class fibonacci {
    public static void main(String[] args) {
        int n=4;
        int c2=funcc(n);
        System.out.println(c2);
    }
    static int  funcc(int n){
        if(n<=1){
            return n;
        }
        int last=funcc(n-1);
        int Slast=funcc(n-2);
        return last+Slast;
    }

}
