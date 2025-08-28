package recursion;

public class functionalSum {
    public static void main(String[] args) {
        int n=3;
        System.out.println(fcc(n));
    }
    static int fcc(int n){
        if(n==0){
            return 0;
        }
        else {
            return n + fcc(n - 1);
        }
    }

}
