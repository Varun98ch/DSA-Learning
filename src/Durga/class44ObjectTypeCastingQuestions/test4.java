package Durga.class44ObjectTypeCastingQuestions;

class A2 {
    int x=777;
}
class B2 extends A2{
    int x=888;
}
class C3 extends B2{
    int x=999;
}
class test{
    public static void main(String[] args) {

        C3 c=new C3();
        System.out.println(c.x);
        System.out.println(((B2)c).x);
        System.out.println(((A2)((B2) c)).x);
    }
}