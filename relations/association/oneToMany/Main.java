package relations.association.oneToMany;

import java.util.*;

class Student {
    private String name;

    Student(String var1) {
        this.name = var1;
    }

    public void getName() {
        System.out.println("student name: " + this.name);
    }
}

class College {
    private String name;
    private List<Student> students;

    College(String name) {
        this.name = name;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void printAllStudents() {
        for (Student student : students) {
            student.getName();
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("Ajay Kumar N");
        Student student2 = new Student("Unni");
        Student student3 = new Student("Ajay Kaz");

        College college = new College("GECWYD");
        college.addStudent(student1);
        college.addStudent(student2);
        college.addStudent(student3);

        college.printAllStudents();
    }
}