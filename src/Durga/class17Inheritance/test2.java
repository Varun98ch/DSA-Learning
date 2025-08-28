package Durga.class17Inheritance;

class one {
    public void m1(){
        System.out.println("varun");
    }
}
class second extends one{
    public void m2(){
        System.out.println("chauhan");
    }
}
class testt2{
    public static void main(String[] args) {
        one a =new second();  //we can declare child class by parent refrence
        a.m1();
    //    a.m2();  we can not access child class by parent refrence
        second b=new second();
        b.m1();
        b.m2();


     //   second c=new one();  //child class can not hold refrence of parent class


    }
}
