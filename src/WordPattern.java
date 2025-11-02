import java.util.HashMap;
import java.util.Map;

public class WordPattern {

    public static void main(String[] args) {

        String pattern = "aaa", s = "aa aa aa aa";
        System.out.println(wordPattern(pattern,s));
    }
    public static boolean wordPattern(String pattern, String s) {
        Map<Character,String> map = new HashMap<>();
        String[] words = s.split(" ");
        if(words.length!= pattern.length()) return false;
        int count = 0;
        for(String word : words){
            if(!map.containsKey(pattern.charAt(count)) && !map.containsValue(word)){
                map.put(pattern.charAt(count),word);
            }
            else if(!word.equalsIgnoreCase(map.get(pattern.charAt(count)))){
                return false;
            }
            count++;
        }
        return true;
    }
}