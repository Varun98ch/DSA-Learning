package Durga.class26Overloadingcase3;

class case3 {
    public void m1(String s){
        System.out.println("String version");
    }
    public void m1(StringBuffer sb){
        System.out.println("String buffer method");
    }

    public static void main(String[] args) {
        case3 D =new case3();
        D.m1("Durga");
        D.m1(new StringBuffer("durgaaa"));
     //   D.m1(null);
        //here null is valid for both but these both stirng are child class of sameobject so
        // if String will going to run then StringBuffer will give left turn right
        //so no on will run
        // THERE WILL BE COMPLIE TIME ERROR
    }
}
