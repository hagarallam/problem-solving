public class IsSubsequence {
    public static void main(String[] args) {
        System.out.println(isSubsequence("acb", "ahbgdc"));
    }
    public static boolean isSubsequence(String s, String t) {
        if(s.isEmpty()) return true;
        boolean same = false;
        int j = 0 ;
        for (int i = 0; i <s.length() ; ) {
            if( j<t.length()){
                if(s.charAt(i)==t.charAt(j)) {
                    i++; j++;
                    same=true;
                }
                else {
                    same=false;
                    j++;
                }
            }
            else{
                same=false;
                break;
            }


        }
        return same;
    }
}
