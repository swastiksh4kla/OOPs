//In hierarchial inheritance, multiple child classes extends single parent 

class Vehicle{  //---PARENT---
    void start(){
        System.out.println("Starting...");
    }
}

class Car extends Vehicle{  //---Child 1---
    @Override
    void start(){
        System.out.println("Starting Car...");
    }
}

class Bike extends Vehicle{  //---Child 2---
    @Override
    void start(){
        System.out.println("Starting Bike...");
    }
}

public class Hierarchial {
    public static void main(String[] args) {
        Vehicle c1 = new Car();      //child 1 object
        c1.start();
        Vehicle b1 = new Bike();    //child 2 object
        b1.start();
    }
}
