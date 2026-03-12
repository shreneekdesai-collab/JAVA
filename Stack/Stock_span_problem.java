package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class Stock_span_problem {

    static void stockspan(int[] arr) {
        int n = arr.length;
        int[] span = new int[n];

        Deque<Integer> s = new ArrayDeque<>();

        s.push(0);
        span[0] = 1;

        for (int i = 1; i < n; i++) {

            while (!s.isEmpty() && arr[s.peek()] <= arr[i]) {
                s.pop();
            }

            
            if (s.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - s.peek();
            }

            s.push(i);
        }

        for (int x : span) {
            System.out.print(x + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {100, 80, 60, 75, 85};
        stockspan(arr);
    }
}
