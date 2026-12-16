package innerclass.nonstaticInnerClass;

class Outer {
    static int val = 10;
    String name = "Ajay";

    class Inner {
        public void execute() {
            System.out.println("this is inner class method");
        }
    }

    // this also possible
    // public void execute() {
    //     Inner obj = new Inner();
    //     obj.execute();
    // }
}

public class Main {
    public static void main(String[] args) {
        Outer outerObj = new Outer();
        Outer.Inner innerObj = outerObj.new Inner();
        innerObj.execute(); 
    }
}


// to access inner class method we need to create outer instance and then using that we can create inner 
// A non-static inner class is associated with a particular outer object, 
// so it can directly access both static and non-static members of that outer object.