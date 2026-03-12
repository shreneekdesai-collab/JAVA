package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class previous_greatest {
    public static void main(String[] args) {
        int[] n={1,8,4,2,3,9};
        findl(n);
    }
    static void findl(int[] a){
        Deque<Integer> s=new ArrayDeque<>();
        for (int i = 0; i < a.length-1; i++) {
           while (!s.isEmpty()&&s.peek()<=a[i]) {
             s.pop();
           }
           if (s.isEmpty()) {
             System.out.println("-1");
           }else{
            System.out.print(s.peek()+" ");
           }

           s.push(a[i]);
        }
    }
}
