import java.util.Arrays;


public class SingleNumber {
    public static void main(String[] args) {
        System.out.println(singleNumber(new int[]{4,1,2,1,2}));
    }

    public static int singleNumber(int[] nums) {
        boolean duplicate = false;
        Arrays.sort(nums);

        if(nums.length==1) return nums[0];

        for (int i = 0 ; i<nums.length-1;i++){
           if(nums[i]!=nums[i+1]){
               if(!duplicate) return nums[i];
               else duplicate = false;
           }
           else duplicate = true;
        }
        return nums[nums.length-1];
    }
}
