package Durga.class30MethodOverloading;

class P {
    public void propety() {
        System.out.println("cash");
    }
    public void marrage(){
        System.out.println("subbluxmi");
    }
}
class C extends P{
    public void marrage(){
        System.out.println("Katrina");
    }
}
class test{
    public static void main(String[] args) {
        P p=new P();
        p.propety();
        C c=new C();
        c.marrage();
        P p1=new C();
        p1.marrage();
    }
}