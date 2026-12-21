//Overriding is called Run Time Polymorphism
class Car{   
    String brand="hero";
    void start(){
        System.out.println(brand+" is starting...");
    }
}

class Electric extends Car{   
    @Override   //overriding the method defined in parent class, this change is only for child not parent class
    void start(){
        System.out.println(brand+" is charging...");

        //super keyword allows to use the parent's original behaviour even after overriding
        //in method, super can be placed anywhere, but in constructor, it must placed at top
        super.start();
    }
}

public class Overriding {
    public static void main(String[] args) {
        Car c1= new Car();
        c1.start();
        Electric e1 = new Electric();
        e1.start();
    }
}
