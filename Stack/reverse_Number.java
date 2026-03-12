package Stack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class reverse_Number {
    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();
        List<Integer> li = new ArrayList<>(Arrays.asList(10, 20, 3, 0));

        // push list elements into stack
        for (int x : li) {
            s.push(x);
        }

        // pop back into list (reverse)
        for (int i = 0; i < li.size(); i++) {
            li.set(i, s.pop());
        }

        System.out.println("Reversed List: " + li);
    }
}

