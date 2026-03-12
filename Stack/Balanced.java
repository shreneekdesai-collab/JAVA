package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class Balanced {
    static boolean isMaching(char a,char b){
        if (a=='['&&b==']') {
            return true;
        }if (a=='{'&&b =='}') {
            return true;
        }if (a=='('&&b==')') {
            return true;
        }
        return false;
    }

    static boolean isbalanced(String s){
        Deque<Character>stack=new ArrayDeque<Character>();
        for(int i=0;i<s.length();i++){
            char x=s.charAt(i);
            if (x=='[' ||x=='(' ||x=='{') {
                stack.push(x);
            }else{
                if (stack.isEmpty()) {
                    return false;
                }
                else if (!isMaching(stack.peek(), x)) {
                    return false;
                }
                else{
                    stack.pop();
                }
            }
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {
        String s="((()";
        if (isbalanced(s))
            System.out.println("Balanced");
        else
            System.out.println("Not Balanced");
    }
}

