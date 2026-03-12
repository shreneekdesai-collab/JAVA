package binarysearch.Binarysearchquestion;
public class QB4 {
    //find the target element in infinite array(array is infinite)
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,55,66,88,99,100};
        int x=55;
        System.out.println(ans(arr, x));
        
    }
    static int ans(int[] arr,int x){
        int start=0;
        int end=1;
        while (x>arr[end]) {
            int temp=end+1;
            // double the box value
            // end=previous end+sizeof*2
            end=end + (end - start + 1) * 2;
            start=temp;
        }
        return  BinarySearch(arr,x,start,end);

    }
    static int BinarySearch(int[] arr,int x,int start,int end){
        while (start<end) {
            int mid=start+(end-start)/2;
            if (arr[mid]>x) {
                end=mid-1;
            }else if(arr[mid]<x){
                start=mid+1;
            }else{
                return mid;
            }
            
        }
        return -1;
        
    }

    
}
