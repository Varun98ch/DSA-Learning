package Durga.class33Overridingcase3;

class A {
    protected void m1(){
                                //scope is increased so valid
    }
}
class C extends A{
    public void m1(){

    }
}

//class A {
//    public void m1(){
//                            //scope of access modifier is same
//    }
//}
//class C extends A{
//    public void m1(){
//
//    }
//}

//class A {
//    public void m1(){
//                          scope is reduced so not valid
//    }
//}
//class C extends A{
//    protected void m1(){
//
//    }
//}
