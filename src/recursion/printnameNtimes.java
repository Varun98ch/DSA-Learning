package recursion;

//public class printnameNtimes {
//    public static void main(String[] args) {
//        name();
//    }
//    static void name(){
//        System.out.println("varun");
//        name();
//    }
//}


public class printnameNtimes {
    public static void main(String[] args) {
        int n=4;
        name(1,n);
    }
    static void name(int i,int n){
        if(i>n){
            return;
        }
        System.out.println("u can");
        name(i+1,n);
    }
}
