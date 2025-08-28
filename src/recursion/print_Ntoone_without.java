package recursion;

public class print_Ntoone_without {
    public static void main(String[] args) {
        int n=5;
        numb(1,n);
    }
    static void numb(int i,int n){
        if(i>n){
            return;
        }
        numb(i+1,n);
        System.out.println(i);
    }
}
