public class MergeAlternately {

    public static void main(String[] args) {
        String word1 = "ab", word2 = "pqrs";
        mergeAlternately(word1,word2);
    }
    public static String mergeAlternately(String word1, String word2) {
        StringBuilder res = new StringBuilder();
        int i = 0 ,j=0;
        boolean flag =true ;
        while(flag){
            flag=false;
            if(i<word1.length()) {
                res.append(word1.charAt(i));
                i++;
                flag=true;
            }
            if(j<word2.length()) {
                res.append(word2.charAt(j));
                j++;
                flag=true;
            }
        }
        return res.toString();
    }
}
