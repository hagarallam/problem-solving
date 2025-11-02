public class LengthOfLastWord {

    public static void main(String[] args) {
        System.out.println(lengthOfLastWord("luffy is still joyboy"));
    }


    public static int lengthOfLastWord(String s) {
        String trim = s.trim();
        String[] res = trim.split(" ");
        return res[res.length-1].length();
    }
}
