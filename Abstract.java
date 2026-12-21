abstract class Car{ //Abstract class is an incomplete blueprint, it's object can't be created
  
    abstract void start();  //abstract method is a method that contains only declaration, no body
                            //its child class's responsbility to write it's body
    void breaks(){
        System.out.println("Breaks Applied...");
    }
}

class Electric extends Car{ //A class extending an abstract class must override its abstract function
    @Override
    void start(){
        System.out.println("Car started...");
    }
}

public class Abstract {
    public static void main(String[] args) {
        Car c1 = new Electric();
        c1.breaks();
        c1.start();
    }
}
