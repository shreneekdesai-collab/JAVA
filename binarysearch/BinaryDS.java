package binarysearch;

public class BinaryDS {
     public static void main(String[] args) {
      int[] arr={1,2,3,4,5,6,7,8,9};
      // int[] arr={9,8,7,6,5,4,3,2,1};
      int x=4;
      System.out.println(bsearch(arr, x));
      // bsearch(arr, x);
      
     }
   //   return the index sorted array
   static int bsearch(int [] arr,int x){
      int start=0;
      int end=arr.length-1;

      while (start<=end) {
         int mid=(start+end)/2;
         if (x<arr[mid]) {
            end=mid-1;
         }else if (x>arr[mid]) {
            start=mid+1;
         }else{
            return mid; 
      }
      // System.out.println(arr[mid]);
   }
   return -1;
   }
}
//    static int bsearch(int [] arr,int x){
//       int start=0;
//       int end=arr.length-1;

//       while (start<=end) {
//          int mid=(start+end)/2;
//          if (x>arr[mid]) {
//             end=mid-1;
//          }else if (x<arr[mid]) {
//             start=mid+1;
//          }else{
//             return mid; 
//       }
//       System.out.println(arr[mid]);
//    }
      


//    // when u dont know the order
//    return -1;
//    }
// }
    

