final class Car{    //final class cannot be inherited by any class
  
    final int maxSpeed = 120;   //final variable cannot be changed 
    final void start(){
        System.out.println("Starting...");//final method cannot be override by child class
    }
}

/*
class Electric extends Car{ //---Error
    @Overrride  //                  ---Error
    void start(){
        System.out.println("Not Starting...");
    }
}
*/

public class FinalKey {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.start();
        //c1.maxSpeed = 23;   //---Error
        System.out.println(c1.maxSpeed);
    }
}
