package relations.aggregation;

class Passport {
    private String passportNumber;

    Passport(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public String getPassportNumber() {
        return passportNumber;
    }
}

class Student {

    private String name;
    private Passport passport;

    Student(String name, Passport passport) {
        this.name = name;
        this.passport = passport;
    }

    public void displayDetails() {
        System.out.println("student name: " + name);
        System.out.println("student passportNumber: " + passport.getPassportNumber());
    }
}

public class Main {
    public static void main(String[] args) {
        Passport passport = new Passport("Ajay@12345");
        Student student1 = new Student("Ajay Kumar N", passport);

        student1.displayDetails();
    }
}