class Car{      //---PARENT---
    String brand="hero";
    void start(){
        System.out.println(brand+" is starting...");
    }
}

class Electric extends Car{     //---CHILD---
    void charge(){
        //brand is being inheriting from Car class
        System.out.println(brand+" is charging...");
    }
}

public class Inheritance {
    public static void main(String[] args) {

        //Parent can't use child's data or functions
        Car c1 = new Car();
        c1.start();

        //Child can use parent's data or functions
        Electric e1 = new Electric();
        e1.start();
        e1.charge();
    }
}
