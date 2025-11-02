public class SquareRoot {

    public static void main(String[] args) {
        System.out.println(mySqrt(2147395599));
    }

    public static int mySqrt(int x) {
        if (x < 2) {
            return x;  // 0 -> 0, 1 -> 1
        }
        int low = 0 ;
        int high = x/2 ;
        while(low<=high){
            int mid = low + (high - low ) /2;
            long res =(long) mid * mid;
            if(res ==x) return mid;
            if(res >x) {
                high = mid-1;
            }
            else{
                low = mid+1;
            }

        }
        return high ;
    }
}
