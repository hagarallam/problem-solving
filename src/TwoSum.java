import java.util.*;

public class TwoSum {

    public static void main(String[] args) {
        int[] nums = new int[]{2,7,11,15};
        int target = 9 ;
        System.out.println(Arrays.toString(twoSumNew(nums, target)));
    }


    public static int[] twoSumNew(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        // 9 -

        /*
        2 -> 0

         */
        for (int i = 0 ; i<nums.length ; i++){
            int num =  target - nums[i];
            if (map.containsKey(num)) {
                return new int[]{map.get(num),i};
            }
            else{
                map.put(nums[i],i);
            }
        }

        return new int[2];
    }



    public static int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        for (int i =0 ; i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    res[0] = i;
                    res[1] = j ;
                    break;
                }
            }
        }

        return res;
    }
}
