
import java.util.Arrays;

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) 
    {
        Arrays.sort(nums1);

        Arrays.sort(nums2);

        int[] merged=new int[nums1.length+nums2.length];

        int i;

        for(i=0;i<nums1.length;i++) //storing nums1 first
        {
            merged[i]=nums1[i];
        }

        //now store nums2
        for(int j=0;j<nums2.length;j++)
        {
            merged[i]=nums2[j];
            i++;//inrcemnet in i each time 
        }

        Arrays.sort(merged);

        int n=merged.length;

        //now find median here
        if(merged.length % 2==0)
        {
            //even length 
            //means takes 2 middle elems
            double median = (merged[n/2] + merged[n/2 - 1]) / 2.0;

            return median;
        }
        else
        {
            //odd length
            //take only middle one
            double median = merged[n/2];

            return median;
        }

        // return -1;
    }
}
public class Leetcode4 {
    
}
