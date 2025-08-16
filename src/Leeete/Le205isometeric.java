package Leeete;

import java.util.HashMap;

public class Le205isometeric {

    public static boolean isIsomorphic(String s, String t) {

        HashMap<Character,Character> hm = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {

        }

        return true ;
    }
    public static void main(String[] args) {
        String  s = "foo", t = "bar" ;
        System.out.println(isIsomorphic(s,t));
    }
}


//

//        for (int i = 0; i < s.length(); i++) {
//char sc = s.charAt(i);
//char tc = t.charAt(i);
//            if (!hm.containsKey(tc)){
//        hm.put(tc,sc);
//            }
//
//                    }
//                    System.out.println(hm);
//
//        for (int i = 0 ; i <s.length();i++){
//char c = hm.get(s.charAt(i));
//            System.out.println(c + " "+s.charAt(i));
//        if (c != s.charAt(i)){
//        return false ;
//        }
//        }