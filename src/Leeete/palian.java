package Leeete;

import java.util.Arrays;
import java.util.HashMap;

public class palian     {

    public static int singleNumber(int[] nums) {
        Arrays.sort(nums);

        for (int i = 0; i <nums.length  ; i = i +2 ) {
            if (nums[i] !=nums[i+1]){
                return nums[i];
            }
        }

//        HashMap<Integer,Integer> hm = new HashMap<>();
//
//        for (int i = 0; i < nums.length; i++) {
//            int x = nums[i];
//            if ( !hm.containsKey(x)){
//                hm.put(x,1);
//            }else {
//                hm.put(x,2);
//            }
//        }
//
//        System.out.println(hm);

        return 0;
    }

    public static void main(String[] args) {
       String s = "A man, a plan, a canal: Panama" ;
//        System.out.println(isPalindrome(s));
        int []nn = {4,2,5,4,3,4,8,5};
        System.out.println(singleNumber(nn));
    }
}
//
//public static boolean isPalindrome(String s) {
//    s =  s.toLowerCase();
//    StringBuilder tr = new StringBuilder();
//    for (int i = 0; i < s.length(); i++) {
//        if (  s.charAt(i) <=  'z' &&  s.charAt(i) >= 'a'  ){
//            tr.append(s.charAt(i));
//        }
//    }
//    int a = 0 ;
//    int b = tr.length()-1;
//    while (tr.charAt(a) == tr.charAt(b)){
//        a++ ;
//        b--;
//        if (a == b ){
//            return true ;
//        }
//
//    }
//
//    return false ;
//}