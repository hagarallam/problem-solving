public class BinarySearch {

    public static void main(String[] args) {
        int[] nums = new int[] {5};
        int target = 5;
        System.out.println(search(nums,target));
    }

    public static int search(int[] nums, int target) {
        int res = -1 ;
        int high = nums.length-1;
        int low = 0;
        int inx;

        while(high>=low){
            inx = (low +high) / 2 ;
            if(nums[inx]==target) return inx;
            else if(nums[inx]>target){
                high = inx-1;
            }
            else{
                low=inx+1;
            }
        }
        return res;
    }
}
