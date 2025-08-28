package Durga.class35OverridingW.R.TStaticMethod;

class P {
    public static void m1(){
        System.out.println("parent");
    }
}
class C extends P{
    public static void m1(){
        System.out.println("child");
    }
}
class test{
    public static void main(String[] args) {
        P p2=new P();
        p2.m1();
        C c=new C();
        c.m1();
        P p1= new C();
        p1.m1();
    }
}