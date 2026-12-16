

class School {
    private String name;

    School() {
        name = "ABC";
    }

    void printschoolName() {
        System.out.println(name);
    }

    void demo() {
        System.out.println("this is school demo");
    }
}

public class Student extends School { // here we give that this student can take all properties of School
    private String name;

    Student(String name) {
        this.name = name;
    }

    void printStudnetName() {
        System.out.println(name);
    }

    @Override
    void demo() {
        System.out.println("this is student demo");
    }//this is called method overrideing ,here we overide this functoin same name in parent
}

class main {
    public static void main(String[] args) {

        // School school=new School();
        // Student student=new Student("ajay");

        // school.printschoolName();
        // student.printStudnetName(); without inheritance, we need to create obj
        // seperately to achive this

        Student std1 = new Student("ajay");
        std1.printStudnetName();
        std1.printschoolName();
        std1.demo();

    }
}