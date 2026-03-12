package linearserch;
import java.util.*;

public class pra {
    public static void main(String arg[]){
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        int n=in.nextInt();
        int[]arr=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=in.nextInt();
        }
        System.out.println(pre(arr,t));
    }
    public static int pre(int []arr,int t){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==t) {
                return i;
            }
        }
        return -1;
    }
}
