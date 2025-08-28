package Durga.class22SignatureMethod;

class test1 {
    public void m1(int i){

    }
    public void m2(String s){

    }

    public static void main(String[] args) {
        test1 T=new test1();
        T.m1(34);
        T.m2("varun");
        //T.m3(12.45);   //it is not found in the method table of the test class
    }
}

//we can not create two methods with signature
//class test1 {
//    public void m1(int i){
//
//    }
//    public void m1(int s){
//
//    }
//
//    public static void main(String[] args) {
//        test1 T=new test1();
//        T.m1(34);
//        T.m2("varun");
//        //T.m3(12.45);   //it is not found in the method table of the test class
//    }
//}
