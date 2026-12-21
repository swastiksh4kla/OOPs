//In multi level inheritance, a child1 class extends parent class but other child2 class extends child1 class

class Vehicle{  //---Grand parent---
    void start(){
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle{  //---Parent---
    @Override
    void start(){
        System.out.println("Car is starting...");
    }
}

class Nexon extends Car{    //---Child---
    @Override
    void start(){
        System.out.println("Nexon is starting...");
    }
}

public class Multi_Level_Inheritance {
    public static void main(String[] args) {
        Vehicle n1 = new Nexon();   //called using grandparent class reference
        n1.start();
        Car n2 = new Nexon();       //called using parent class reference
        n2.start();
    }
}
