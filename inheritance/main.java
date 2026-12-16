

class School{
    private String name;
    School(){
        name="ABC";
    }
    void printschoolName(){
       System.out.println(name);
    }
}
class Student extends School{ // here we give that this student can take all properties of School
    private String name;
    Student(String name){
        this.name=name;
    }
    void printStudnetName(){
       System.out.println(name);
    }
}

class Parent extends Student{
    private String name;
    Parent(String name,String studentName){
        super(studentName);
        this.name=name;
    }
    
    void printParentName(){
        System.out.println(name);
    }
}


public class main{
    public static void main(String[] args){

       Parent prnt=new Parent("anil", "ajay");

       prnt.printParentName();
       prnt.printStudnetName();
       prnt.printschoolName();

    }
}