import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LengthOfLongestSubstring {

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("jbpnbwwd"));
    }
    public static int lengthOfLongestSubstring(String s) {
        int max = 0 ;
        int current = 0 ;
        Map<Character,Integer> map = new HashMap<>();
        for (int i = 0 ; i <s.length();i++){
            char c = s.charAt(i);
            if(!map.containsKey(c)){
                current++;
                map.put(c,i);
            }
            else {
                max = Math.max(current, max);
                current = 0;
                i = map.get(c);
                map.clear();

            }
        }
        return Math.max(current, max);
    }

}
