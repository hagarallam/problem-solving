public class FindIndexOfFirstOccurance {

    public static void main(String[] args) {
        System.out.println(strStr("dddsadbutsad","sad"));
    }

    public static int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);
    }
}
