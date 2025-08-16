package Leeete;

public class Le67binary {


    public static int strStr(String haystack, String needle) {
        int x =   haystack.indexOf(needle);

        if (haystack.contains(needle)) return x ;
        return  -1 ;
    }
    public static String addBinary(String a, String b) {
        int x = Integer.parseInt(a);
        int y = Integer.parseInt(b);

        System.out.println(x & y );

        return "jb";
    }
    public static void main(String[] args) {
//          String a = "11", b = "1" ;
//        System.out.println(addBinary(a,b));

       String haystack = "sadbutsad", needle = "sad" ;
        System.out.println(strStr(haystack,needle));
    }
}
