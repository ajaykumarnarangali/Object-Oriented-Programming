package innerclass.localInnerClass;

class Outer {
    static int val = 10;
    String name = "Ajay";

    public void execute() {
        class Inner {
            public void execute() {
                System.out.println("this is inner class method");
            }
        }
        Inner obj = new Inner();
        obj.execute();
    }
}

public class Main {
    public static void main(String[] args) {
        Outer outerObj = new Outer();
        outerObj.execute();
    }
}

// Declaration: It is declared inside a method and can only be used within that method.
// Access: It can access members of the outer class, including static and non-static members.
// Local variables: It can access local variables of the enclosing method only if they are final or effectively final.