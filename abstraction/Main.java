
abstract class Car {

    Car(){
        System.out.println("Car constructure is called");
    }

    public abstract void start();

    public void noise() {
        System.out.println("Noise.....");
    }
}

abstract class Dealer extends Car {
    int noofCars;
    
}

// another way
// interface Car {
//     public void start();

//     // only default and static can use . only support in java 8

//     default void noise() {
//         System.out.println("Noise.....");
//     }

//     static void noofTyres() {
//         System.out.println("Noof Tyres:4.....");
//     }

// }

// class manual implements Car{} this is way create child using interface right

class ManualCar extends Dealer {
    public void start() {
        System.out.println("manual car is starting.....");
    }

    // public void manualFeature(){
    // System.out.println("it is manual feature");
    // }
}

class AutoMaticCar extends Car {
    public void start() {
        System.out.println("automatic car is starting.....");
    }
}

class Test{
    public  void  test(){
        System.err.println("testste");
    }
}

public class Main {
    public static void main(String[] args) {

        Car manual = new ManualCar();// this is industrial way . so that can we can hide logic , and provide needed
                                     // part.

                                     Test t=new Test();
                                     t.test();

        manual.start();
        manual.noise();
        // manual.manualFeature() it give error .because , it not mentioned in parent

        // ManualCar manual1=new ManualCar();// this is like normal object creation ,
        // manual1.start();
        // manual1.noise();
        // manual1.manualFeature();

        Car automatic = new AutoMaticCar();
        automatic.start();
        automatic.noise();

    }
}

// 1. Easy to add common features (using normal methods in parent)
// If you add a normal method in the parent class,
// → ALL child classes automatically get it.
// → Child does NOT need to override it unless they want to.

// 2. Force child classes to implement a feature (using abstract methods)
// If you put an abstract method in the parent:
// → Every child must add its own version
// → If they don’t, compiler gives error

// here constructure is there
// we cant create instacne of abstract class beacuse , it is like incomplete construction.