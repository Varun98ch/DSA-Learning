package Durga.class37Overridingwrtvariable;

class Pii{
    static String s="parent";
}
class Cii extends Pii{
    String s="child";
}
class test1{
    public static void main(String[] args) {
        Pii p=new Pii();
        System.out.println(p.s);
        Cii c=new Cii();
        System.out.println(c.s);
        Pii p1=new Cii();
        System.out.println(p1.s);

    }
}