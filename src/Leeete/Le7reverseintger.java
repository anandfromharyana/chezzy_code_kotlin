package Leeete;


import java.util.ArrayList;

public class Le7reverseintger {

    public static int reverse(int x) {

        boolean yes = false ;
        if(x < 0 ){
            yes = true ;
            x = - x ;
        }

        long ans = 0 ;
        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0 ; x > 0; i++ ){
            int temp = x % 10 ;
            arr.add(temp);
            x = x / 10 ;

        }

        for (int i =  0 ; i < arr.size()  ; i++) {
            ans = ans*10 + arr.get(i) ;
        }

        if (ans > Integer.MAX_VALUE){
            return 0 ;
        }

        if (yes){
            return (int) -ans ;
        }else {
            return (int) ans;
        }

    }

    public static void main(String[] args) {
        int x =  1534236469 ;
        System.out.println(reverse(x));
    }
}
