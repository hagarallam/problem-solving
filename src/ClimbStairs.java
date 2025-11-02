import java.util.Arrays;
public class ClimbStairs {


    public static void main(String[] args) {
        System.out.println(climbStairs(3));
    }


    public static int climbStairs(int n) {
        int first = 1 ;
        int second = 1;
        int res = first;
        for(int i = 2 ; i<=n;i++){
            res = first + second;
            first = second ;
            second =res;
        }
        return res;
    }

    public static int climbStairs2(int n) {
       int[] array = new int[n+1];
        Arrays.fill(array,-1);

        return climbStairsHelper(n,array);
    }

    private static int climbStairsHelper(int n, int[] array) {
        if(n<=1) return 1;

        if(array[n]!=-1){
            return array[n];
        }
       array[n] = climbStairsHelper(n - 1,array) + climbStairsHelper(n - 2,array);
        return array[n];
    }
}
