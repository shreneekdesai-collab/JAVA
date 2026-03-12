package binarysearch.Binarysearchquestion;
public class QBfloaring {
    public static void main(String[] args) {
        int[] arr={2,3,5,9,14,16,18};
        int x=15;
        System.out.println(floaring(arr, x));
        
    }
    // return the idx of gretest no<=x
    static int  floaring(int[] arr,int x){
        int start=0;
        int end =arr.length-1;
        while (start<=end) {
            int mid=(start+end)/2;
            if (arr[mid]>=x) {
                end=mid-1;
            }else if (arr[mid]<=x) {
                start=mid+1;
            }else{
                return mid;
            }
            
        }
        return arr[end];
    }
}
