//Median of two sorted arrays

/*Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays.

The overall run time complexity should be O(log (m+n)).

Example 1:

Input: nums1 = [1,3], nums2 = [2]
Output: 2.00000
Explanation: merged array = [1,2,3] and median is 2.
Example 2:

Input: nums1 = [1,2], nums2 = [3,4]
Output: 2.50000
Explanation: merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.*/

import java.util.*;
public class leetCode_4 {
    public double findMedianSortedArrays(int nums1[], int nums2[]){
        int merged[]= new int[nums1.length + nums2.length];

        System.arraycopy(nums1, 0, merged,0,nums1.length);
        System.arraycopy(nums2, 0, merged, nums1.length, nums2.length);
        Arrays.sort(merged);

        int n= merged.length;
        if (n % 2 == 1) {

            return merged[n/2];
        }else {
            return (merged[n/2]+ merged[n/2 -1])/2.0;
        }
    }

    public static void main(String[] args){
        int nums1[]={1,2};
        int nums2[]= {3,4};
        leetCode_4 solution = new leetCode_4();
        double median= solution.findMedianSortedArrays(nums1 , nums2);

        System.out.println(median);



    }
}




/*import java.util.*;
public class solution {
    public double findMedianSortedArrays(int nums1[], int nums2[]){
        int merged[]= new int[nums1.length + nums2.length];

        System.arraycopy(nums1, 0, merged,0,nums1.length);
        System.arraycopy(nums2, 0, merged, nums1.length, nums2.length);
        Arrays.sort(merged);

        int n= merged.length;
        if (n % 2 == 1) {

            return merged[n/2];
        }else {
            return (merged[n/2]+ merged[n/2 -1])/2.0;
        }
    }



    }

*/