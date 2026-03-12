package LambadaFunctions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
// without using lambada function using anonymus function

public class evenOdd {

    static void printFound(Collection<Integer> c,Predicate<Integer>p){
        for(int x:c){
            if (p.test(x)) {
                System.out.print(x+" ");
            }
        }
    }
    public static void main(String[] args) {
        Predicate<Integer> iseven=new Predicate<Integer>() {
            public boolean test(Integer x){
                return (x%2==0);
            }
        }; 
        List<Integer> li=new ArrayList<>(Arrays.asList(10,5,4,3,8));
        printFound(li,iseven);
    }
}
