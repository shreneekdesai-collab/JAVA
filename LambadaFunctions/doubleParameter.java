package LambadaFunctions;
interface test2{
    void print(int a,int b);
}
public class doubleParameter {
    static void fun(test2 t,int a,int b){
        t.print(a,b);

    }
    public static void main(String[] args) {
        fun((x,y)->System.out.println(x+y),12,20);
    }
}
