package Durga.class23Overloading;

class Test {
    public void m1(){
        System.out.println("no varun");
    }
    public void m1(int i) {
        System.out.println("int varun");
    }
    public void m1(double d){
        System.out.println("double varun");
    }
    public static void main(String[] args) {
        Test t=new Test();
        t.m1();
        t.m1(89);
        t.m1(23.45);
    }
}

