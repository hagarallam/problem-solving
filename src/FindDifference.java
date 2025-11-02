import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindDifference {

    public static void main(String[] args) {
        int[] nums1 = new int[]{1,2,3}, nums2 = new int[]{2,4,6};
        System.out.println(findDifference(nums1,nums2));
    }

    public static List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> res = new ArrayList<>();
        Map<Integer,Boolean> map1 = new HashMap<>();
        Map<Integer,Boolean> map2 = new HashMap<>();

        for (int n : nums1){
            map1.putIfAbsent(n,true);
        }
        for (int n : nums2){
            map2.putIfAbsent(n,false);
        }
       List<Integer> num1 = new ArrayList<>();
        for(int n : map1.keySet()){
            if(!map2.containsKey(n)){
                num1.add(n);

            }

        }
        res.add(0,num1);
        List<Integer> num2 = new ArrayList<>();

        for(int n : map2.keySet()){
            if(!map1.containsKey(n)){
                num2.add(n);

            }

        }
        res.add(1,num2);
        return res;
    }
}
