class Car{  // A blueprint that defines data and actions. It doesn't take memory until objects are created

    //Instance variables
    String brand;
    int year;
    //Constructor is called automatically when an object is created, it doesn't return anything
    //Used to assign the inital values
    //if there is no constructor defined, java automatically generates it when object is created

    Car(String brand, int year){
        //this looks outside constructor
        this.year = year;//constructor's parameter
        this.brand=brand;
    }

    //Method without parameters and returning value
    void display(){
        System.out.println("\nBrand: "+brand+"\nYear: "+year);
    }
}

public class ClassAndObject {
    public static void main(String[] args) {

        //Creating objects
        //methods or variables from class Car can be accessed only using these objects followed by dot operator
        Car c1 = new Car("Honda", 2022);
        Car c2 = new Car("Hero", 2024);

        //calling method with object created for Car
        c1.display();//displays the values assigned for c1 object
        c2.display();//displays the values assigned for c2 object
        System.out.println(c1.brand);
    }
}
