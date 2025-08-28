package Durga.class17Inheritance;

class A {
    public void m1(){
        System.out.println("varun");
    }
}
class B extends A{
    public void m2(){
        System.out.println("chauhan");
    }
}
class Test{
    public static void main(String[] args) {
        A a=new A();
        a.m1();
       // a.m2();
    }
}

