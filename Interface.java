interface Car{  //Pure abstraction, no object can be created same as abstract
    void start();   //Declare only, no body, implementing class must override it
}

interface Bike{
    void kick();
}

class Electric implements Car,Bike{ //implementing multiple interfaces
  
    @Override
    public void start(){    //Interface's All methods must be public
        System.out.println("Starting...");
    }
  
    @Override
    public void kick(){
        System.out.println("Kicked...");
    }
}

public class Interface {
    public static void main(String[] args) {
        Car c1 = new Electric();
        c1.start();
        Bike b1 = new Electric();
        b1.kick();
    }
}
