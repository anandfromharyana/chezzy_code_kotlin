package Leeete;

import java.util.Arrays;

public class Le6zigzag {
    public static String convert(String s, int numRows) {
        String ans = "";
        int x = s.length();

        if(numRows == 1 ||  x == 1 || numRows >= x ){
            return s ;
        }
//        System.out.println(x);
        char c[][] = new char [numRows][x ];

        int count = 0;

        int i = 0 ;int j = 0 ;

        while (count <  x ) {

            for (i = 0  ; i < numRows && count<x; i++) {
               System.out.println(count);
                c[i][j]  = s.charAt(count);
                count++;
            }

            int total = i + j -1 ;
//            System.out.println("tptal = " + total);

            int p = 0 ;
          //  int q = total - p -1  ;
                        

            for (p = numRows-1 ; p > 1 && count < x  ; p--) {
//                System.out.println(count);
                c[p-1][total - p +1 ] = s.charAt(count ) ;
                count++;
            }

            j = j +numRows -1;

        }  
//        for (int a = 0 ; a <c.length ; a++){
//
//            for (int u = 0; u < c[0].length; u++) {
////                if (c[a][u] != ' ') {
//
////                }
//                ans =  ans+ c[a][u]  ;
////                System.out.print(c[a][u] + " ");
//            }
////            System.out.println();
//        }


        System.out.println((int) c[1][1]);
        for (int a = 0 ; a < c.length ; a++){

            for (int b = 0 ; b < c[0].length ; b++){
                 if ((int) c[a][b] == 0)   {
                     continue;
                 }
                ans = ans + c[a][b];
            }
        }
//        System.out.println(Arrays.deepToString(c));
        return ans;
    }

    public static void main(String[] args) {
        String s = "ABC";
        int  numRows = 2;

        System.out.println(convert(s,numRows));
    }
}
