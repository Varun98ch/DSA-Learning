package Durga.class27Overloadingcase4;

class case4 {
    public void m1(int i){
        System.out.println("general method");
    }
    public void m1(int ...i){
        System.out.println("var arg method");
    }

    public static void main(String[] args) {
        case4 t=new case4();
        t.m1();
        t.m1(10,20);
        t.m1(10);
    }
}
