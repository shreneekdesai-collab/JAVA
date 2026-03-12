package LambadaFunctions;

interface test1 {
    void print(int b);
}

public class SingleParameterLF {

    static void fun(test1 l, int b) {
        l.print(b);
    }

    public static void main(String[] args) {

        fun(x -> System.out.println(x), 10);

    }
}
