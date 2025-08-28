package Durga.class44ObjectTypeCastingQuestions;

class test1 {
    public void m1(){
        System.out.println("parent");
    }
}
class child extends test1{
    public void m2(){
        System.out.println("child");
    }
}
class myclass{
    public static void main(String[] args) {
        child c=new child();
        c.m1();
        c.m2();
        ((test1)c).m1();
       // ((test1)c).m2();
    }
}
