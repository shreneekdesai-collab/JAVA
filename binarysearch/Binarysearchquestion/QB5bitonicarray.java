package binarysearch.Binarysearchquestion;
// find peek in mountain array
public class QB5bitonicarray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,3,2,1};
        System.out.println(peakIdx(arr));
        
    }
    static int peakIdx(int[] arr){
        int start=0;
        int end=arr.length-1;

        while (start<end) {
            int mid=(start+end)/2;
            if (arr[mid]>arr[mid+1]) {
                end=mid;
            }else {
                start=mid+1;
            }
            
        }
        return start;
        
    }

}
