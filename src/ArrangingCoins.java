public class ArrangingCoins {
    public static void main(String[] args) {
        System.out.println(arrangeCoins(10));
    }

    public static int arrangeCoins(int n) {
        int row = 1 ;
        // n = 5
        while(n>row+1){
            row++ ; // 3
            n-=row;// 2
        }
        return row;
    }
}
