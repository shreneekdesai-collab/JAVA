package javaBasics;import java.util.Scanner;
public class reverseOFnumseries {
    public static void main(String[] args) {
        System.out.println("write the num series:");
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int rem=0;
        int ans=0;
        while(n>0){
            rem=n%10;
            n/=10;
            ans=ans*10+rem;
        }
        System.out.println(ans);

        }
        

    } 

