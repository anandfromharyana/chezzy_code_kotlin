package Leeete

import kotlindone.forr

//HashMap<Integer,String> hm = new HashMap<>();
//
//        for (int i = 0; i < s.length()-1; i = i +2) {
//            char c = s.charAt(i);
//            int d  = -48 + s.charAt(i+1)  ;
//
//            hm.put(d,hm.getOrDefault(d,"")+c);
//        }
//
//        System.out.println(hm);
//        for (Integer k : hm.keySet()){
//            if (hm.get(k).contains("R") && hm.get(k).contains("B")&&hm.get(k).contains("G")){
//                ans++;
//            }
//        }
//         return ans ;
fun main() {

    val str : String = "B0B6G0R6R0R6G9"
    println(countPoints(str))
}


fun countPoints(rings: String): Int {

    var  ans = 0

    val hm : HashMap<Int,String> = HashMap<Int,String>()

     for ( i in 0..rings.length-1 ){

        if (i%2==1){
            continue;
        }

        val ch : Char= rings.get(i)
        val x : Int = rings.get(i+1).toInt()-48

        hm.put(x,hm.getOrDefault(x,"")+ch)
     }


    for(i : Int in hm.keys){
        var str = hm.get(i)+""
        if ("R" in str  && "G" in str && "B" in str){
            ans++
        }
    }
    return ans
}