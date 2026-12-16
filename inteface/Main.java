
interface CarInterface {
    int carNumber = 10;// this is final variable and cant change,but accessable in child class correct
                       // way ,,, static final int varName= value;

    void start();

    void noofGears();

    default void airbags() {
        System.out.println("Car have inbuild airbag");
    }
}

interface SunRoof {
    void sunroof();
}

class ManualCar implements CarInterface, SunRoof {
    public void start() {
        System.out.println("Manual car is starting......" + carNumber);
    }

    public void noofGears() {
        System.out.println("Manual car have 6 gears");
    }

    public void sunroof() {
        System.out.println("manual car have sun roof");
    }
}

public class Main {
    public static void main(String[] args) {
        CarInterface manualCar = new ManualCar();
        manualCar.start();
        manualCar.noofGears();
        manualCar.airbags();

    }
}

// java 8 onwards, interface have default and static method. default it can
// override by child class
// there is no constructure in interface
// can implement multiple interfaces.
// interface also allow inheritance
