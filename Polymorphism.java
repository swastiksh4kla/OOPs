//Method Overriding is called Run Time Polymorphism
//Method Overloading (multiple functions with same name but different number of parameters or their type) is called Compile Time Polymorphism
class Car{   
    String brand="hero";
    void start(){
        System.out.println(brand+" is starting...");
    }
}

class Electric extends Car{   
    //run-time polymorphism
    @Override   
    void start(){
        System.out.println(brand+" is charging...");
    }

    //compile-time polymorphism
    void start(int model){
        System.out.println("Model: "+model);
    }
}

public class Polymorph {
    public static void main(String[] args) {
        Car c1 = new Electric();
        Car e1 = new Car();
        c1.start();
        e1.start();
    }
}
