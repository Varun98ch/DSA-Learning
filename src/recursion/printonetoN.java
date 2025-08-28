package recursion;

//Question print for 1 t N
//public class printonetoN {
//    public static void main(String[] args) {
//        int n=5;
//        number(1,n);
//    }
//    static void number(int i,int n){
//        if(i>n){
//            return ;
//        }
//        System.out.println(i);
//        number(i+1,n);
//    }
//}


//Queestion print from N to 1
public class printonetoN {
//    public static void main(String[] args) {
//        int n=4;
//        number(n,1);
//    }
//    static void number(int n,int i){
//        if(n<=0){
//            return;
//        }
//        System.out.print(n + " ");
//        number(n-1,i);
//    }

//                                    OR

    public static void main(String[] args) {
        int n=5;
        numb(n,n);
    }
    static void numb(int i,int n){
        if(i<1){
            return;
        }
        System.out.println(i);
        numb(i-1,n);
    }
}










