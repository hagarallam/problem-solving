public class Palindrome {

    public static void main(String[] args) {
        System.out.println(isPalindrome("0P"));
    }

    public static boolean isPalindrome(String s) {
        StringBuilder formatted = new StringBuilder();

        StringBuilder reverse  = new StringBuilder();
        s = s.trim();
        s = s.toLowerCase();
        for (int i = 0, j = s.length()-1 ; i<s.length();i++,j--){
            if(Character.isAlphabetic(s.charAt(i)) || Character.isDigit(s.charAt(i))){
                formatted.append(s.charAt(i));
            }
            if(Character.isAlphabetic(s.charAt(j)) || Character.isDigit(s.charAt(j))){
                reverse.append(s.charAt(j));
            }
        }

        return formatted.toString().equalsIgnoreCase(reverse.toString());
    }
}
