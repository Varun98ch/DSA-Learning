package Durga.class25Overloadingcase2;

class case2 {
    public void m1(Object k){
        System.out.println("object version");
    }
    public void m1(String s){
        System.out.println("String version");
    }

    public static void main(String[] args) {
        case2 c=new case2();
        c.m1(new Object());
        c.m1("varun");
        c.m1(null);
        //here if both arguments matched so child method get the priority but of there no child method ---
        // only parent method so parent method will get the chance
    }
}
