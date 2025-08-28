package Durga.class15encapsulation;

class class15Encapsulation {
    private double Balance;

    public double getBalance(){
        return Balance;
    }
    public void setBalance(double amount){
        this.Balance =this.Balance+ amount;
    }
}


//The getBalance() method is an example of a getter method in Java. Getter methods are used to retrieve or "get" the value of a
// private variable from outside the class in which the variable is defined. In object-oriented programming, it's common to encapsulate
// data (using private access modifiers) and provide controlled access to this data through public methods like getters and setters.
//
//Purpose of getBalance():
//Encapsulation: The balance variable is private, meaning it can't be accessed directly from outside the class.
// The getBalance() method provides a controlled way to access the value of balance while still keeping the variable itself private.
//
//Read-Only Access: By providing a getter without a corresponding setter, you can make the balance variable read-only from outside
// the class. This means other classes can see the balance but cannot modify it directly.


