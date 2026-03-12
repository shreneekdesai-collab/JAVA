package binarysearch;
// https://leetcode.com/problems/search-a-2d-matrix/

import java.util.Scanner;

public class leet2d {
     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();   
        int k = in.nextInt();   
        int t = in.nextInt();   

        int[][] m = new int[n][k];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                m[i][j] = in.nextInt();
            }
        }

        System.out.println(searchMatrix(m, t));
    }
    public static boolean searchMatrix(int[][] m, int t) {
        int r=0;
        int c=m.length-1;
        while(r<m.length&&c>0){
            if(m[r][c]==t){
                return true;
            }else if(m[r][c]<t){
                r++;
            }else{
                c--;
            }
        }

        return false;
    }
}
