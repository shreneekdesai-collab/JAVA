package Recursion;

import java.util.Scanner;

public class valid_palindrome_number {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        System.out.println(palindrome(n));
    }
    static boolean palindrome(int n){
        
        if (revers(n,0)==n) {
            return true;
        }else{
            return false;
        }
        
    }
    static int revers(int n,int sum){
        
        if (n==0) {
            return sum;
        }
        int rem=n%10;
        return revers(n/10, sum*10+rem);
    }
}
