package Leeete;

public class hmmmh  {
    public static int isPrefixOfWord(String sentence, String searchWord) {



        return  -1;
    }

    public static void main(String[] args) {

        String str = "i love eating burger" ;
        String word = "burg";
        System.out.println(isPrefixOfWord(str,word));
//        HashMap<String , Integer> hm = new HashMap() ;
//
//
//        for (int i = 0 ; i < 5 ; i ++){
//           if (hm.containsValue(7)){
//               return; // false ;
//           }
//        }
//
//        return;
//
//        int arr[] = {3,4,5,1,6,7,8,9,0}  ;
//
//        for (int i = 0 ; i < arr.length ; i++ ){
//
//            for (int j = 0 ; j < arr.length;j++){
//                if (arr[i] == 2 * arr[j])  {
//                    return;
//                }
//            }
//        }
    }
}

















//
//        if ( !sentence.contains(searchWord)){
//        return  - 1;
//        }
//
//
//StringBuilder str = new StringBuilder(sentence);
//
//int ans = 1 ;
//        while (str.toString().contains(searchWord)){
//        if (str.charAt(0) == ' '){
//ans++;
//        }
//        str.deleteCharAt(0);
//           if (!str.toString().contains(searchWord)){
//        break;
//        }
//
//
//        }
//
//        return ans;