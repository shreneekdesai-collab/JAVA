package GG;

import java.util.Scanner;

public class findnumber_agter_decimal_point {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String nums=in.nextLine();

        int pos=nums.indexOf(".");
        if(pos<0){
            return;
        }else{
            System.out.println(nums.substring(pos+1));
        }
    }
}
