import java.util.*;

public class GroupAnagram {

    public static void main(String[] args) {

        String[] strs = new String[]{""};
        System.out.println(groupAnagrams(strs));

    }

    public static List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> lists = new ArrayList<>();
        Map<String,List<String>> map = new HashMap<>();

        for (int i = 0 ;i<strs.length;i++){
            char[] charArray = strs[i].toCharArray();
            Arrays.sort(charArray);
            List<String> mapOrDefault = map.getOrDefault(Arrays.toString(charArray), new ArrayList<>());
            mapOrDefault.add(strs[i]);
            map.put(Arrays.toString(charArray), mapOrDefault);
        }

        for(List<String> words : map.values()){
            lists.add(words);
        }

        return lists;
    }
}
