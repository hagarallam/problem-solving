public class MaximumAverageSubarrayI {

    public static void main(String[] args) {
        int[] nums = new int[] {1,12,-5,-6,50,3};
        int k = 4;
        System.out.println(findMaxAverageBetter(nums,k));
    }


    public static double findMaxAverageBetter(int[] nums, int k) {
        if(nums == null || nums.length == 0) return 0.0;
        if(nums.length == 1) return nums[0];

        int maxSum = 0;

        for (int i = 0; i < k; i++) {
            maxSum+=nums[i];
        }
        int sum = maxSum;
        for (int i = k; i < nums.length; i++) {
            sum = sum +nums[i]-nums[i-k];
            if(sum>maxSum){
                maxSum=sum;
            }
        }


        return (double) maxSum /k;
    }
    public static double findMaxAverage(int[] nums, int k) {
        if(nums == null || nums.length == 0) return 0.0;
        if(nums.length == 1) return nums[0];

        double maxAvg = Double.NEGATIVE_INFINITY ;
        // 1,12,-5,-6,50,3
        for (int i = 0; i <=nums.length-k; i++) {
            int sum = 0 ;
            for (int j = i; j < i+k; j++) {
                sum +=nums[j];
            }
            double avg = (double) sum /k;
            if(avg>=maxAvg){
                maxAvg = avg;
            }
        }

        return maxAvg;
    }
}
