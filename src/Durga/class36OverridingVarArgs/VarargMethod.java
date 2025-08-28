package Durga.class36OverridingVarArgs;

class P{
    public void m1(int ...i){
        System.out.println("parent");
    }
}
class C extends P{
    public void m1(int i){
        System.out.println("child");
    }
}
class test{
    public static void main(String[] args) {
        P p=new P();
        p.m1(10);
        C c=new C();
        c.m1(10);
        P p1=new C();
        p1.m1(10);
    }
}
