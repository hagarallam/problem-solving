import java.util.*;

public class isomorphicStrings {

    public static void main(String[] args) {
        System.out.println(isIsomorphic("paper","title"));
    }

    public static boolean isIsomorphic(String s, String t) {
        Map<Character,List<Integer>> map1 = new LinkedHashMap<>();
        Map<Character,List<Integer>> map2 = new LinkedHashMap<>();

        for (int i = 0 ; i<s.length();i++){
            List<Integer> orDefault = map1.getOrDefault(s.charAt(i), new ArrayList<>());
            orDefault.add(i);
            map1.put(s.charAt(i), orDefault);
            orDefault = map2.getOrDefault(t.charAt(i), new ArrayList<>());
            orDefault.add(i);
            map2.put(t.charAt(i),orDefault);
        }
        List<List<Integer>> values1 = map1.values().stream().toList();
        List<List<Integer>> values2 = map2.values().stream().toList();;
        for(int i = 0 ; i <values1.size();i++){
            List<Integer> list1 = values1.get(i);
            List<Integer> list2 = values2.get(i);
            if(!list1.equals(list2)) return false;
        }
        return true;
    }
}
