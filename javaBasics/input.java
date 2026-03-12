package javaBasics;
import java.util.Scanner;

// public class input {
//     public static void main(String[] args) {
//         Scanner input= new Scanner(System.in);
//         System.out.println(input.nextInt());
//     }
    
// }*/

import java.util.Scanner;

public class input{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System .out.println("enter name:");
        String name=input.nextLine();
        System.out.println("your name is:"+name);
        int rollno=input.nextInt();
        System.out.println("your roll number is:"+rollno);
        System.out.println("enter percentage:");
        float n=input.nextFloat();
        System.out.println("enter percentage is:"+n);

    }
}

   
