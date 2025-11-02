public class Flowers {
    public static void main(String[] args) {
        int[] flowerbed = new int[]{0,0,1,0,0,0,0,1,0,1,0,0,0,1,0,0,1,0,1,0,1,0,0,0,1,0,1,0,1,0,0,1,0,0,0,0,0,1,0,1,0,0,0,1,0,0,1,0,0,0,1,0,0,1,0,0,1,0,0,0,1,0,0,0,0,1,0,0,1,0,0,0,0,1,0,0,0,1,0,1,0,0,0,0,0,0};
        System.out.println(canPlaceFlowers(flowerbed,17));
    }

    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        if(n==0) return true;
        if (flowerbed.length==1) return flowerbed[0]==0;
        int i = 0;
        while(i <flowerbed.length && n!=0) {
            if(flowerbed[i]==0){
                if((i==flowerbed.length-1 && flowerbed[i-1]==0)){
                    flowerbed[i]=1;
                    i+=2;
                    n--;
                } else if (i<flowerbed.length-1 && flowerbed[i+1]==0 && (i==0||  flowerbed[i-1]!=1)) {
                    flowerbed[i]=1;
                    i+=2;
                    n--;
                }
                else i++;
            }
            else i++;
        }
        return n==0;
    }
}
