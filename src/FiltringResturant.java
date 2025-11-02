import java.util.*;
import java.util.stream.Stream;

public class FiltringResturant {
    public static void main(String[] args) {
        int[][] restaurants = {
                {1, 4, 1, 40, 10},  // id, rating, veganFriendly, price, distance
                {2, 8, 0, 50, 5},
                {3, 8, 1, 30, 4},
                {4, 10, 0, 10, 3},
                {5, 1, 1, 15, 1}
        };

        int veganFriendly = 0, maxPrice = 50, maxDistance = 10;
//        int[][] restaurants = {
//                {5381,42893,0,41516,75892},
//                {39690,32224,1,13232,71333},
//                {80137,75889,0,32126,28857},
//                {2671,31951,1,9481,35136},
//                {72248,9296,0,2820,83281}
//        };
//        int veganFriendly = 0, maxPrice = 38119 ,maxDistance = 98400;
        System.out.println(filterRestaurants2(restaurants,veganFriendly,maxPrice,maxDistance));
    }

    public static List<Integer> filterRestaurants(int[][] restaurants, int veganFriendly, int maxPrice, int maxDistance) {
        List<Integer> ids = new ArrayList<>();
        int maxRate = 0  , maxIndx = 0;
        for (int i = 0; i < restaurants.length; i++) {
            if((veganFriendly==0 || restaurants[i][2]==veganFriendly) && restaurants[i][3]<=maxPrice && restaurants[i][4]<=maxDistance){
                if(!ids.isEmpty()){
                    if(restaurants[i][1]>maxRate){
                        ids.add(maxIndx,restaurants[i][0]);
                        maxRate = restaurants[i][1];
                    }
                    else if(restaurants[i][1]==maxRate){
                        if(restaurants[i][0] >= restaurants[maxIndx][0]){
                            ids.add(maxIndx,restaurants[i][0]);
                        }
                        else{
                            ids.add(maxIndx+1,restaurants[i][0]);
                        }
                    }
                    else{
                        ids.add(restaurants[i][0]);
                    }
                }
                else{
                    ids.add(restaurants[i][0]);
                    maxRate = restaurants[i][1];
                }
            }
        }
        return ids;
    }

    public static List<Integer> filterRestaurants2(int[][] restaurants, int veganFriendly, int maxPrice, int maxDistance) {
        List<Integer> ids = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < restaurants.length; i++) {
            if((veganFriendly==0 || restaurants[i][2]==veganFriendly) && restaurants[i][3]<=maxPrice && restaurants[i][4]<=maxDistance){
                map.put(restaurants[i][0],restaurants[i][1]);
            }
        }
        Object[] array = map.keySet().toArray();
        Arrays.sort(array);
        int maxRate=0 , maxIdx=0;
        for (int i = 0; i < array.length; i++) {
            int rate  = map.get(array[i]);
            if(rate>=maxRate){
                ids.add(maxIdx, (Integer) array[i]);
                maxRate=rate;
                maxIdx = i ;
            }
            else{
                ids.add(i);
            }
        }
        return ids;
    }

}
