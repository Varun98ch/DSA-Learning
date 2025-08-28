package recursion;

public class print_onetoN_withoutiplusone {
    public static void main(String[] args) {
        int n=3;
        numb(n);
    }
    static void numb(int n){
        if(n<1){
            return;
        }
        numb(n-1);
        System.out.println(n);

    }
}
