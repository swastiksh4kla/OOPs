//In multiple inheritance, a child has 2 parents, but a class can extend only 1 parent
//In java multiple inheritance not allowed, to achieve multiple inheritance use interface instead of class

interface Accelerate{  //---Parent 1
    void start();
}

interface Brake{    //---Parent 2
    void stop();
}

class Car implements Accelerate, Brake{  //Implementing both parents
    @Override   //Parent 1 method
    public void start(){
        System.out.println("Car is starting...");
    }
    @Override   //Parent 2 method
    public void stop(){
        System.out.println("Car is stopping...");
    }
}

public class Multiple_Inheritance {
    public static void main(String[] args) {
        Car c1= new Car();
        c1.start();
        c1.stop();
    }
}
