package Durga.class12interface;

import java.security.Provider;

interface inter1 {
    public void m1();
    public void m2();
}

//abstract class ServiceProvider implements inter1{
//    public void m1(){
//
//    }
//}

class SubServiceProvider extends ServiceProvider{
    public void m2()
    {

    }
}