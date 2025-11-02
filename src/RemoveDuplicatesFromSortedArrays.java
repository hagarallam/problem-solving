import java.util.Collections;

public class RemoveDuplicatesFromSortedArrays {

    public static void main(String[] args) {

        int[] nums = new int[]{3,2,2,3};
        int val = 3;
        System.out.println(removeElement(nums,val));

    }


    public static int removeElement(int[] nums, int val) {
        int res = 0;
        for (int i =0 ; i<nums.length;i++){
            if(nums[i]!=val){
                nums[res++] = nums[i];
            }
        }
        return res;

    }

    // THE ANSWER
    public static int rmvDup(int[] nums){
        int k=1;
        for (int i=1;i<nums.length;i++){
            if (nums[i] != nums[i-1]) {
                nums[k]=nums[i];
                k++;
            }



        }
        return k;
    }



    public static int removeDuplicates(int[] nums) {
        int res = 1;
        int number = nums[0] ;
        for (int i = 1 ; i < nums.length;i++){
            if(number==nums[i]){
                number=nums[i];
                nums[i]= 9999;
            }
            else {
                number = nums[i];
                int j = i ;
                res++;
                while(nums[j-1]==9999){
                    nums[j-1] = number;
                    nums[j] = 9999;
                    j--;
                }
            }
        }
        return res;
    }

}
