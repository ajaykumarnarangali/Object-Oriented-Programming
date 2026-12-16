package innerclass.staticInnerClass;

class Outer {
    static int val = 10;
    String name = "Ajay";

    static class Inner {
        public void execute() {
            System.out.println("this is inner class method");
        }
    }

    public void execute() {
        Inner obj = new Inner();
        obj.execute();
    }
}

public class Main {
    public static void main(String[] args) {
        Outer.Inner innerObj = new Outer.Inner();
        innerObj.execute();

        Outer outerObj=new Outer();
        outerObj.execute();
    }
}

// Belongs to the outer class, not its object. You can create it without
// creating an outer class object.
// Can directly access only static members of the outer class. To access
// non-static members, it needs an outer class object.
// Created using the outer class name:
// The outer class can create an object of its static nested class.