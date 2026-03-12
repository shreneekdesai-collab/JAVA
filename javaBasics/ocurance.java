package javaBasics;
import java.util.Scanner;
public class ocurance {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the num series");
        int n = input.nextInt();
        System.out.println("enter the num ");
        int num = input.nextInt();
        int rem = 0;
        int count = 0;
        while (n > 0) {
            rem = n % 10;
            if (rem == num) {
                count++;
            }
            n = n / 10;
        }
        System.out.println(count);
        
    }
}

