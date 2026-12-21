class Car{
    //Copy of static variables dont create separately for each object creation, they share original one
    static String model = "Nexon";  //static variable's value can be changed its not final
    int speed = 120;

    //A static function can be called without object declaration (Car.start())
    static void start(){
        System.out.println(model+" is Starting...");    //Normal variables can't be used in static functions because static isn't linked with any object
        
        //System.out.println("Starting with speed of: "+speed); //give error because 'Speed' isn't static but model is
    }
}

public class StaticKey {
    public static void main(String[] args) {
        Car.start();    //static function called without using object
      
        /*Car c1 = new Car();
        System.out.println(c1.model);   //here c1.model 
        
        Car c2 = new Car();                   //and c2.model are sharing same memory space
        System.out.println(c2.model);   //no separate copy created for both*/

        System.out.println(Car.model);  //Like static methods, variables also can be accessed without object
    }
}
