
public class School{
    private String name;
    School(){
        name="ABC";
    }
    void printschoolName(){
       System.out.println(name);
    }
}
class Student extends School{ 
    private String name;
    Student(String name){
        this.name=name;
    }
    void printStudnetName(){
       System.out.println(name);
    }
}

class Teacher extends School{
    private String name;
    Teacher(String name){
        this.name=name;
    }

    void printTeacherName(){
        System.out.println(name);
    }
}


class main{
    public static void main(String[] args){

        Student std=new Student("ajay");
        std.printStudnetName();
        std.printschoolName();

        Teacher tchr=new Teacher("new teacher");
        tchr.printTeacherName();
        tchr.printschoolName();

    }
}