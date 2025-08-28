package Durga.class24OverloadingCase1;

//who is responsible to perform method resolution?
//Complier is responsible to perform method resolution based on reference type. hence overloading
// is also called as compile time polymorphis ,static polymorphis ,early binding
class test1 {
    public void m1(int i){
        System.out.println("int arg");
    }
    public void m1(float f){
        System.out.println("float arg");
    }

    public static void main(String[] args) {
        test1 t=new test1();
        t.m1(10);
        t.m1(10.3f);
        t.m1('a');  //this is car type and we do not have char type so
        //it will promote char type to int type
        t.m1(10l);//long promoted to float
       // t.m1(10.5);//it is double type so now it can not be promoted  and ther is no exact method so it will give ccomplie time error
    }
}
