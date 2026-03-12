package LambadaFunctions;

import java.util.Arrays;

class Point{
    int x,y;
    Point(int x,int y){
        this.x=x;
        this.y=y;
    }
}
public class SortNumber {
    public static void main(String[] args) {
        Point arr[]={new Point(30, 20),
            new Point(5,10),
            new Point(2,8)
        };
        Arrays.sort(arr,(b1,b2)->b1.x-b2.x);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].x+" "+arr[i].y);
        }
    }
}
