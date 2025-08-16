package Leeete;

import java.util.Arrays;
import java.util.HashMap;

public class Le319Bulbswicther {

    public static int bulbSwitch(int n) {
        int x = 0 ;
//
//        int arr[] = new int[n+1];
//
//        for (int i = 0; i < n; i++) {
//            arr[i] = 0 ;
//        }
////        System.out.println(Arrays.toString(arr));
//        for (int i = 1; i <= n; i++) {
//
//            for (int j = 0; j <= n; j++) {
//                if(j % i == 0 ){
//                    if ( arr[j] == 0 ){
//                        arr[j] = 1 ;
//                    }else {
//                        arr[j] = 0 ;
//                    }
//                }
//
//            }
////            System.out.println(Arrays.toString(arr));
//        }

        for (int i = 1 ; i <= n ; i++) {
            if (i*i < n ){
                x++;
            }
//            if (arr[i] == 1 ){
//                x++;
//            }
        }

        return x ;



//       int x  = 0 ;
//        HashMap<Integer,Integer> hm = new HashMap<>();
//
//        for (int i = 1 ; i < n ; i ++){
//            hm.put(i,1);
//        }
//
//        for (int i = 1; i <= n; i++) {
//
//            for (int j = 0; j <= n; j++) {
//                 if(j % i == 0 ){
//                     if ( hm.get(i).equals(i) ){
//                         hm.replace(i,1) ;
//                     }else {
//                        hm.replace(i,0);
//                     }
//                 }
//
//            }
//        }
//        System.out.println(hm);
//
//       return  x ;
    }

    public static void main(String[] args) {
        System.out.println(bulbSwitch(5));
    }
}




