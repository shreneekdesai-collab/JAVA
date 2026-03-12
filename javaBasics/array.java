package javaBasics;
import java.util.ArrayList;

import java.util.Arrays;
import java.util.Scanner;

// public class array {
//     public static void main(String[] args) {
//         Scanner in=new Scanner(System.in);
//         int[] arr=new int[5];
//         arr[0]=23;
//         arr[1]=24;
//         arr[2]=25;
//         arr[3]=26;
//         arr[4]=27;
//         System.out.println(arr[3]);
        
//         input using for loop
//         for(int i=0;i<arr.length;i++){
//             arr[i] = in.nextInt();}
//         }for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");

//         } 
//         for(int num :arr){
//             System.out.print(num+" ");
//         }

//         String[] str=new String[4];
//         for (int i=0;i<str.length;i++){
//             str[i]=in.next();
//         }
//         System.out.println(Arrays.toString(str));
//         str[1]="kunal";
//         System.out.println(Arrays.toString(str));
//     }
// }

// public class array {

//     public static void main(String[] args) {
//         int [] num={1,5,6,7,9};
//         System.out.println(Arrays.toString(num));
//         change(num);
//         System.out.println(Arrays.toString(num));
//     }
//     static void change(int [] arr){
//         arr[0]=99;

//     }
// }

// 2D array

// public class array {

//     public static void main(String[] args) {
//         Scanner in=new Scanner(System.in);
//         int[][] arr=new int[3][3];
//         System.out.println(arr.length);

//         for(int row=0;row<arr.length;row++){
//             for(int col=0;col<arr[row].length;col++){
//             arr[row][col]=in.nextInt();
//         }
//     // }  for(int row=0;row<arr.length;row++){
//     //     for(int col=0;col<arr[row].length;col++){
//     //     System.out.print( arr[row][col]+" ");
//     // }
//     // System.out.println();
//         }
//         // for(int row=0;row<arr.length;row++){
//         //     System.out.println(Arrays.toString(arr[row]));

//         // }
//         //enhance for loop
//         for(int[] a:arr){
//             System.out.println(Arrays.toString(a));

//         }
        
//     }
//     }


// Array list 
// public class array {

//     public static void main(String[] args) {
//         Scanner in =new Scanner(System.in);
//         ArrayList<Integer> list=new ArrayList<>(10);

//         list.add(65);
//         list.add(65);
//         list.add(65);
//         list.add(65);
//         list.add(65);
//         list.add(65);
//         list.add(65);
//         list.add(65);
//         list.add(65);
//         list.add(65);
//         list.add(65);
//         System.out.println(list);
//         for(int i=0;i<5;i++){
//             list.add(in.nextInt());
//         }
//         System.out.println(list);
//     }
// }


// question

// public class array {

//     public static void main(String[] args) {
//         Scanner in =new Scanner(System.in);
//         int[] arr={1,2,3,4,5,6};
//         System.out.print(Arrays.toString(arr));
//         swap(arr,1,2);
//         // System.out.print(Arrays.toString(arr));

//         System.out.println(Arrays.toString(arr));
//     }
//     static void swap(int[] arr,int idx1,int idx2){
//         int temp=arr[idx1];
//         arr[idx1]=arr[idx2];
//         arr[idx2]=temp;

//     }
// }


// public class array {

//     public static void main(String[] args) {
//         int[] arr={1,2,3,4,5,6};
//         System.out.println(maxrange(arr,1,5));
//     }
//     static int maxrange(int[] arr,int start,int end){
//         int maxrange=arr[start];
//         for(int i=start;i<end;i++){
//             if(arr[i]>maxrange){
//                 maxrange=arr[i];
//             }

//         }
//         return maxrange;
//     }
// }

