import java.util.*;

public class CloseString {

    public static void main(String[] args) {
        System.out.println(closeStrings("aaabbbbccddeeeeefffff","aaaaabbcccdddeeeeffff"));
        // a  2
        // b  3      {2-> 2}, {3,1},{4,1}
        // z  4
        // c  2

        // a  3
        // b  3    {3,3}{2,1}
        // z  3
        // c  2
    }

    public static boolean closeStrings(String word1, String word2) {
        Map<Character,Integer> map = new HashMap<>();
        Map<Character,Integer> map2 = new HashMap<>();

        if(word1.length()!=word2.length()) return false;

        for(char c : word1.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(char c : word2.toCharArray()){
            map2.put(c,map2.getOrDefault(c,0)+1);
        }

        for(char c : map.keySet()){
            if(!map2.containsKey(c)) return false;
        }
        for(char c : map2.keySet()){
            if(!map.containsKey(c)) return false;
        }

        List<Integer> n1 = new ArrayList<>(map.values());
        List<Integer> n2 = new ArrayList<>(map2.values());

        Collections.sort(n1);
        Collections.sort(n2);

        for (int i = 0; i < n1.size(); i++) {
            if(!Objects.equals(n1.get(i), n2.get(i))) return false;
        }

        return true;

    }
}
