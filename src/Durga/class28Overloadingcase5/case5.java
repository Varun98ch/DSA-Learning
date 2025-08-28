package Durga.class28Overloadingcase5;

class case5 {
    public void m1(int i,float f){
        System.out.println("int float method");
    }
    public void m1(float f,int i){
        System.out.println("float int method");
    }

    public static void main(String[] args) {
        case5 t=new case5();
        t.m1(10,10.5f);
        t.m1(10.5f,10);
        //t.m1(10,10);       //both method matched after promotion. it is ambiguous so CE.
        //t.m1(10.5f,10.5f);  //both method can not be created to float to int so CE.

    }
}
