package GG;

import java.util.Scanner;

public class missing_char {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String world1 = in.nextLine();
        String world2 = in.nextLine();

        for (int i = 0; i < world1.length(); i++) {
            boolean ispresent = false;
            char c = world1.charAt(i);

            for (int j = 0; j < world2.length(); j++) {
                if (c == world2.charAt(j)) {
                    ispresent = true;
                    break;
                }
            }

            if (!ispresent) {
                System.out.print(c); // directly print instead of using ans[]
            }
        }
    }
}

