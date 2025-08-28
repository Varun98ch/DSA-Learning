package Durga.class8AbstractclassvsMethod;

abstract class vechile {
    //public abstract int getnoofwheel();
}
class Bus extends test2{
    public int getnoofwheel(){
        return 6;
    }
}
class car extends test2{
    public int getnoofwheel(){
        return 4;
    }
}
public class test2{
    public static void main(String[] args) {
        Bus b =new Bus();
        System.out.println(b.getnoofwheel());

        car c=new car();
        System.out.println(c.getnoofwheel());
    }
}
