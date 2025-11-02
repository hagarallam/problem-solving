public class MoveZeros {
    public static void main(String[] args) {
        int[] num = new int[] {0,1,0,3,12};
        moveZeroes(num);
    }

    public static void moveZeroes(int[] nums) {
        int c = 0 ;
        for (int i = 0 ; i<nums.length;i++){
            if(nums[i]!=0){
                nums[c++] = nums[i];
            }
        }
        for (int i = c ; i<nums.length;i++){
            nums[i]=0;
        }
        System.out.println(nums);
    }

    public static void moveZeroes2(int[] nums) {
        int temp = 0 ;
        //0,1,0,3,12
        for (int i = 0 ; i<nums.length;i++){
            if(nums[i]!=0) {
                temp = nums[i];
                
            }
        }

        System.out.println(nums);
    }
}

