# OOPs
The 4 pillars of OOP are Inheritance, Polymorphism, Abstraction and Encapsulation.


# CLASS 
-> A blueprint that defines data and actions. It doesn't take memory until objects are created.
->Creating objects:-
        methods or variables from class Car can be accessed only using these objects followed by dot operator
        Car c1 = new Car("Honda", 2022);
        c1.display();

# CONSTRUCTOR
->Constructor is called automatically when an object is created, it doesn't return anything
->Used to assign the initial values
->If there is no constructor defined, java automatically generates it when object is created
->This keyword is used to assign a method's or constructor's data value to instance variable
-> such as:- this.year(looks outside constructor) = year(constructor's parameter);

# ENCAPSULATION
->Wraps data and methods into a single unit, by using private keyword, and can be accessed using getters or modified using setters
-> This keeps the data safe
->Let, private String brand="Hero";
        System.out.println(c1.brand); ---not valid
        c1.brand = "Nexon";   ---not valid
        they can be accessed using getters method and modified using setters method only

# INHERITANCE
->Allows child classes to inherit data and methods of their parent class.
->A child class uses parent class's data and methods using 'extends' keyword
->A child class can extend only single parent
->A child class can use parent's data but a parent can't

# POLYMORPHISM
->Poly stands for many and morph stands for forms
->Run Time Polymorphism also called method overriding: Function is overridden. 
    On runtime compiler identifies overridden function.
->Compile Time Polymorphism also called method overloading: More than 1 function with same name 
    but different number of parameters or their type. Which function is to call is determined at the time of compilation.
->super keyword allows to use the parent's original behavior even after overriding
    in method, super can be placed anywhere, but in constructor, it must placed at top
    super.start();

# ABSTRACTION
->Abstraction hides the implementation details from the user and provides only functionality, it contains only declaration no body.
->Abstraction can be achieved using Abstract classes or Interfaces:
    ->Abstract: Abstract provide 0-100% Abstraction, an Abstract method must be overridden in its child class to provide its body.
        ->Only single abstract class can be extended by child class
    ->Interface: Interface provides 100% Abstraction, same as Abstract interface's methods must be overridden in its child class.
        ->Multiple Interfaces can be implemented on a class
        ->all methods must be public while overriding, because they are public initially in interface
