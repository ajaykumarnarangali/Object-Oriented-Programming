package innerclass.anonymouseInnerClass;

interface Sample {
    public void execute();
}

public class Main {
    public static void main(String[] args) {
        Sample outerObj = new Sample() {
            public void execute() {
                System.out.println("just anonymouse class");
            }
        };
        outerObj.execute();
    }
}


// No class name: We create and implement a class at the same time as creating its object.
// Usage: Commonly used for one-time implementations of interfaces or abstract classes.
// Access: Can access outer class members and local variables that are final or effectively final.
// we can override exist inerface
// ArrayList<Integer> list = new ArrayList<Integer>() {
    // @Override
    // public boolean add(Integer value) {
        // System.out.println("Adding: " + value);
        // return super.add(value);
    // }
// };

// list.add(10);
// list.add(20); like this 