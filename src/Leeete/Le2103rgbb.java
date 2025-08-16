package Leeete;

import java.util.HashMap;

public class Le2103rgbb     {

    public static int rrggb(String s ){
        int ans = 0 ;


        HashMap<Integer,String> hm = new HashMap<>();

        for (int i = 0; i < s.length()-1; i = i +2) {
            char c = s.charAt(i);
            int d  = -48 + s.charAt(i+1)  ;

            hm.put(d,hm.getOrDefault(d,"")+c);
        }

        System.out.println(hm);
        for (Integer k : hm.keySet()){
            if (hm.get(k).contains("R") && hm.get(k).contains("B")&&hm.get(k).contains("G")){
                ans++;
            }
        }
         return ans ;

    }
    public static void main(String[] args) {
        String s = "B0B6G0R6R0R6G9";
        System.out.println(rrggb(s));
    }
}
