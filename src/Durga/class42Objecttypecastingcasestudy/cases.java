package Durga.class42Objecttypecastingcasestudy;

class base1 {}
class base2{}
class der1 extends base1{}
class der2 extends base1{}
class der3 extends base2{}
class der4 extends base2{}


class test{
    public static void main(String[] args) {
        base2 b =new der4();
        der4 d = (der4) b; //----no compile time error, no runtime error
//        Base1 b1 = (Base1) b; //----compile time error
        base2 b2 = (base2) b;
//        Object o = (Der3) b; //----no compile time error, no runtime error
//        Base2 b3 = (Base1) b;
    }
}
