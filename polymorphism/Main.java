class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}

class Parent {
    static void print(){
        System.out.println("Hello world");
    }
    void display() {
        System.out.println("iam parent");
    }
}

class Child extends Parent {
    void display() {
        // super.print(); give error, super means instatnce of parent. so static is not part of instance, it is the part of class itself
        Parent.print();// this is the way we calling static method in child class
        System.out.println("iam child");
    }
}

public class Main {
    public static void main(String[] args) {

        Calculator calc = new Calculator();
        //static binding, ie , in compilation time , know which is matching function .
        //so this is compile time polymorphism
        System.out.println(calc.add(1, 1));

        // dynamic binding , classes are load on runtime, so it is 
        // dynamic polymorphism
        Child obj = new Child();
        obj.display();

    }
}


// Polymorphism means “many forms.”
// It allows the same method name or object to perform different actions depending on the context — that is,
// which object or data type is using it.
// polymorphism is the mechanism that decides which function or method to pick, depending on the context.

// Method overloading works at compile time because the compiler decides which method to call based on the number
// and type of parameters before the program runs.

// method overriding works at runtime because classes and their actual objects are only known when the program runs.

// return type of funciotn not support method overloading
// static method cant be override