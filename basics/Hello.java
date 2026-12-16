/*Data types in java*/
// byte	8 bits	-128 to 127
// short	16 bits	-32,768 to 32,767
// int	32 bits	-2,147,483,648 to 2,147,483,647
// long	64 bits	-9,223,372,036,854,775,808 to 9,223,372,036,854,775,807

// float	32b	~6–7 digits decimal rep	3.14f, -0.001f
// double	64b	~15 digits decimal rep	3.1415926535

// we must need to add f in float . by default it take as double 
// char must in ''
// boolean 

// import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        /*
         * String name="Ajay Kumar";
         * System.out.println(name + " has length of " + name.length());
         * String s1="name1";
         * String s2="name1";
         */
        // here both referencing same . because stirn are same
        // == compare
        // Class == compares equals() compares
        // String references values (overridden in String)
        // Custom obj references references by default, values if overridden
        /*
         * Boolean isEqual=s1==s2;
         * System.out.println(isEqual);
         * System.out.println("hello world");
         */
        /* 
        Scanner input = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter age: ");
        int age = input.nextInt();

        System.out.println("Name: " + name + ", Age: " + age);
        System.out.println();
        input.close();*/

        /*int x=10;
        double y=x;
        System.out.println(y); this is possible because , integer can converted to double . here there is no loss ,
        ---IMPLICIT Type Conversion--- : java auto matically convert 
        */

        /*
        double x=10;
        int y=x;
        System.out.println(y); this is not possible because , double can't converted to int . 
        because there is a lost ie, 10.7-->10  .7 will be a lose ,
        so this will not do, automatically. 

        so int y=(int)x; this will work . because we forcefully change to int 
        ---EXPLICIT Type Conversion---
        */

       /* final int a=10;
        a=3;
        System.out.println(a); it is like const in js, cant reassign or redeclare */ 
    }
}
