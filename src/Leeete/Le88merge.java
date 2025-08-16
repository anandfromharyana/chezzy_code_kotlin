package Leeete;

import java.util.ArrayList;
import java.util.Arrays;

public class Le88merge {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
//
//        ArrayList<Integer> arr = new ArrayList<>();
//        for (int i = 0 ; i < m ; i++){
//            arr.add(nums1[i]);
//        }
//
//        for (int i = 0 ; i < n ; i++){
//            arr.add(nums2[i]);
//        }
//        arr.sort((o1, o2) -> 0);
        for (int i = n , j = 0 ; i < m+n && j < n  ; i++,j++){
            nums1[i] = nums2[j];
        }

        Arrays.sort(nums1);

    }
    public static void main(String[] args) {
       int nums1[] = {1, 2, 3, 0, 0, 0} , m = 3 ,nums2[] = {2, 5, 6}, n = 3 ;
          merge(nums1,m,nums2,n);
        System.out.println(Arrays.toString(nums1)) ;
    }
}
