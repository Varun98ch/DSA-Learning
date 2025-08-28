package recursion;

public class parametarizedSum {
    public static void main(String[] args) {
        int n=4;
        funcc(n,0);
    }
    static void funcc(int i,int sum){
        if(i<1){
            System.out.println(sum);
            return;
        }
        funcc(i-1,sum+i);

    }
}
