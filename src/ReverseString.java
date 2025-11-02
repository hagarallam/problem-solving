public class ReverseString {
    public static void main(String[] args) {
        char[] s = new char[]{'H','a','n','n','a','h'};
        reverseString(s);
    }

    public static void reverseString(char[] s) {
        // 'h','e','l','l','o'
        //
        char temp;
        for(int i = 0 , j=s.length-1 ; i<=j ;i++,j--){
            temp = s[i];
            s[i] = s[j];
            s[j] = temp;
        }
    }

}

