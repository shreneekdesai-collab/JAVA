// public class functionoverloading {
//     public static void main(String[] args) {
//         fun(11);
//         fun("swati patil");
//     }
//     static void fun(int a){
//         System.out.println(a);
//     }
//     static void fun(String name){
//         System.out.println(name);
// }
// }

// public class functionoverloading {

//     public static void main(String[] args) {
//         int ans=sum(4,5);
//         int ans1=sum(4,5,6);
//         System.out.println(ans);
//         System.out.println(ans1);
//     }
//     static int sum(int a,int b){
//         return a+b;
//     }static int sum(int a,int b,int c){
//         return a+b+c;
//     }
// }

// Question 

// import java.util.Scanner;

// public class functionoverloading {

//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
//         int n=in.nextInt();
//         boolean ans=isPrime(n);
//         System.out.println(ans);
// }
//     static Boolean isPrime(int n){
//         if(n<=1){
//             return false;
//         }
//         int c=2;
//         while(c*c<=n){
//             if(n%c==0){
//                 return false;
//             }
//             c++;
//         }
//         return true;

//     }
// }

// import java.util.Scanner;

// public class functionoverloading {

//     public static void main(String[] args) {
//         Scanner in =new Scanner(System.in);
//         int n=in.nextInt();
//         // boolean ans=armstrong(n);
//         // System.out.println(ans);

//         for(int i=100;i<=999;i++){
//             if(armstrong(i)){
//             System.out.println(i + " ");
//             }

//         }
//     }
//     static boolean armstrong(int n){
//         int sum=0;
//         int org=n;
//         while (n>0) {
//            int rem=n%10;
//            n=n/10;
//            sum+=rem*rem*rem;
        
        
//         }
//         return (sum==org);
        
//     }
// }

    
