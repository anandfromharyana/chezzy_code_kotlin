package Leeete;

public class common {
    public static String longestCommonPrefix(String[] strs) {
        int limit = strs[0].length() ;

        String ans = "";
         String temp = strs[0];
        char c = temp.charAt(0);

        int x = 1 ;
        int count = 0 ;
        while (x <= strs.length){

            System.out.println(x);
            if (strs[x].charAt(strs[x].length()-1 ) == c ){
                ans = ans + c ;
                count++ ;
                c = temp.charAt(count);
                x = 0 ;
            }
            if (strs[x].charAt(count) != c ){
                break;
            }


            x++;
        }

        return ans;

    }
    public static void main(String[] args) {
       String strs[] = {"flower", "flow", "flight"}   ;
        System.out.println(longestCommonPrefix(strs));
    }
}
