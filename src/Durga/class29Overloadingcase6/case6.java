package Durga.class29Overloadingcase6;

class Animal {
}
class Monkey extends Animal{

}
class test{
    public void m1(Animal a){
        System.out.println("animal version");
    }
    public void m1(Monkey m){
        System.out.println("monkey version");
    }

    public static void main(String[] args) {
        test t=new test();
        Animal a=new Animal();
        t.m1(a);
        Monkey m=new Monkey();
        t.m1(m);
        Animal a1=new Animal();
        t.m1(a1);

    }
}
