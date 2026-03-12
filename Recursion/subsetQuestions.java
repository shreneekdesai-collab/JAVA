package Recursion;

import java.util.Scanner;

public class subsetQuestions {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        remove(str, "");
    }

    static void remove(String word, String ans) {
        // Base condition
        if (word.isEmpty()) {
            System.out.println(ans);
            return;
        }

        char ch = word.charAt(0);

        if (ch == 'a') {
            remove(word.substring(1), ans);   // skip 'a'
        } else {
            remove(word.substring(1), ans + ch); // include character
        }
    }
}

