import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class LastNonEmptyString {

    public static void main(String[] args) {
        System.out.println(lastNonEmptyString("abcd"));
    }

    public static String lastNonEmptyString(String s) {
        StringBuilder res = new StringBuilder();
        Map<Character,Integer> map = new LinkedHashMap<>();
        for(char c : s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int max = map.get(s.charAt(0)) ;
        for(char c : map.keySet()){
            if(map.get(c)>=max){
                res.append(c);
            }
        }
        return res.toString();
    }
}
