class Car{  
    private String brand; //Private keyword providing encapsulation

    Car(String brand){
        this.brand=brand;
    }

    //getter
    public String getBrand(){
        return brand;
    }

    //setter
    public void setBrand(String brand){
        this.brand = brand;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Car c1 = new Car("Honda");

        //variables with private keyword cannot be accessed or modified directly
        //System.out.println(c1.brand); ---not valid
        //c1.brand = "Nexon";   ---not valid
        //they can be accessed using getters method and modified using setters method
       c1.setBrand("Hero");
       System.out.println(c1.getBrand());
    }
}
