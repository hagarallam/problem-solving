public class ReverseWords {

    public static void main(String[] args) {
        System.out.println(reverseWords("  the sky is   blue  "));
    }

    public static String reverseWords(String s) {
        StringBuilder res = new StringBuilder();
        s = s.trim();
        String[] words = s.split(" ");
        for(int i = words.length-1;i>=0;i--){
            String word = words[i].trim();
            if(word.isEmpty()|| word.equals(" ")) continue;
            else res.append(word);
            if(i>0) res.append(" ");
        }
        return res.toString();
    }
}
