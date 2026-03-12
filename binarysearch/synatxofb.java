package binarysearch;

import java.util.Scanner;

public class synatxofb {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("eneter the size:");
        int n=in.nextInt();
        System.out.println("eneter the target:");
        int t=in.nextInt();

        int a[]=new int[n];
        for (int i = 0; i < a.length; i++) {
            a[i]=in.nextInt();

        }
        System.out.println(present(a,t,n));
    }
    public static int present(int a[],int t,int n){
        
        int start=0;
        int end=n-1;

        
        while (start<=end) {
            int mid=start+(end-start)/2;
            if (a[mid]==t) {
                return mid;
            }else if(a[mid]>t){
                end=mid-1;
            }else{
                start=mid+1;
            }
            
        }
        return -1;
    }
}
