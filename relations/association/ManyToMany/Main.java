package relations.association.ManyToMany;

import java.util.*;

class Student {
    private String name;
    private List<Course> courses;

    Student(String var1) {
        this.name = var1;
        this.courses = new ArrayList<>();
    }

    public void getName() {
        System.out.println("student name: " + this.name);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void printAllCourses() {
        System.out.println("student name: " + this.name);
        for (Course course : courses) {
            course.getName();
        }
    }
}

class Course {
    private String name;
    private List<Student> students;

    Course(String name) {
        this.name = name;
        this.students = new ArrayList<>();
    }

    public void getName() {
        System.out.println("course name: " + this.name);
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void printAllStudents() {
        System.out.println("course name: " + this.name);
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

        Course course1 = new Course("CN");
        Course course2 = new Course("OS");
        Course course3 = new Course("DSA");

        student1.addCourse(course3);
        student1.addCourse(course1);

        student2.addCourse(course3);
        student2.addCourse(course2);

        student3.addCourse(course1);
        student3.addCourse(course2);
        student3.addCourse(course3);

        course1.addStudent(student1);
        course1.addStudent(student3);

        course2.addStudent(student2);
        course2.addStudent(student3);

        course3.addStudent(student1);
        course3.addStudent(student2);
        course3.addStudent(student3);

        student1.printAllCourses();
        student2.printAllCourses();
        student3.printAllCourses();

        course1.printAllStudents();
        course2.printAllStudents();
        course3.printAllStudents();
    }
}