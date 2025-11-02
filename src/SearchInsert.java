public class SearchInsert {

    public static void main(String[] args) {
        int[] nums = new int[]{1};
        int target = 0 ;
        System.out.println(searchInsert(nums,target));
    }

    public static int searchInsert(int[] nums, int target) {

        if(target>nums[nums.length-1])return nums.length;

        for (int i = 0 ;i<nums.length;i++){
           if(nums[i]==target){
               return i;
           }
           else if(nums[i]>target ){
              return i;
           }
        }
        return -1;
    }
}
