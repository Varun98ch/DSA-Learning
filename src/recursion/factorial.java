package recursion;

public class factorial {
    public static void main(String[] args) {
        int n=5;
        int c2=fucc(n);
        System.out.println(c2);
    }
    static int fucc(int n){
        if(n==1){
            return 1;
        }
        else{
            return n*fucc(n-1);
        }
    }
}
