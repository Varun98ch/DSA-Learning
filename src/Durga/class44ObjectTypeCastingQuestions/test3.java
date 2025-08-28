package Durga.class44ObjectTypeCastingQuestions;

class P {
    public static void m1(){
        System.out.println("A");
    }
}
class Q extends P{
    public static void m1(){
        System.out.println("B");
    }
}
class R extends Q{
    public static void m1(){
        System.out.println("C");
    }
}
class test3{
    public static void main(String[] args) {
        R c=new R();
        c.m1();
        ((Q)c).m1();
        ((P)((Q)c)).m1();
    }
}

