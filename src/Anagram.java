import java.util.*;

public class Anagram {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";

        System.out.println(isAnagramNew(s,t));
    }



    private static boolean isAnagramNew(String s, String t) {

        if(s.length()!=t.length()) return false;

        int[] chars = new int[26];

        for(int i = 0 ;i<s.length();i++){
            chars[s.charAt(i)-'a']++;
            chars[t.charAt(i)-'a']--;
        }

        for(int c : chars){
            if (c!=0) return false;
        }

        return true;
    }



        // Arrays
    private static boolean isAnagram1(String s, String t) {

        if(s.length()!=t.length())return false;


        char[] charArray1 = s.toCharArray();
        Arrays.sort(charArray1);
        char[] charArray2 = t.toCharArray();
        Arrays.sort(charArray2);

       for (int i = 0 ; i<charArray1.length;i++){
           if(charArray1[i]!=charArray2[i])return false;
       }

        return true;
    }




    //Map
    private static boolean isAnagram2(String s, String t) {

        if(s.length()!=t.length())return false;

        Map<Character,Integer> characters1 = new TreeMap<>();
        Map<Character,Integer> characters2 = new TreeMap<>();

        for (int i = 0 ; i<s.length();i++) {
            if(!characters1.containsKey(s.charAt(i))){
                characters1.put(s.charAt(i),1);
            }
            else{
                Integer count = characters1.get(s.charAt(i));
                characters1.put(s.charAt(i), ++count);
            }
        }
        for (int i = 0 ; i<t.length();i++) {
            if(!characters2.containsKey(t.charAt(i))){
                characters2.put(t.charAt(i),1);
            }
            else{
                Integer count = characters2.get(t.charAt(i));
                characters2.put(t.charAt(i), ++count);
            }
        }

        if(!characters1.keySet().equals(characters2.keySet()))return false;

        for (int i = 0 ; i < characters1.size();i++){
            if(!characters1.get(s.charAt(i)).equals(characters2.get(s.charAt(i))))return false;
        }

        return true;
    }

}


