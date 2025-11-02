import java.util.*;

public class ArrayIntersection {
    public static void main(String[] args) {
        int [] nums1 = new int[]{1,2,2,1} , nums2 = new int []{2,2};
        System.out.println(intersection(nums1,nums2));
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        Map<Integer,Integer> nums = new HashMap();
        if(nums1.length<nums2.length){
            for(int n : nums1) nums.put(n,1);
        }else{
            for(int n : nums2) nums.put(n,1);

        }
        for(int j = 0 ; j<nums2.length; j++){
            if(!nums.containsKey(nums2[j]))  nums.remove(nums2[j]);
        }

        return nums.keySet().stream().mapToInt(Integer::intValue).toArray();
    }
}
