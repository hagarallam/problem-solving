public class gcdOfStrings {
    public static void main(String[] args) {
        String str1 = "ABCDEF", str2 = "ABC";
        System.out.println(gcdOfStrings(str1, str2));
    }

    public static String gcdOfStrings(String str1, String str2) {
        StringBuilder res = new StringBuilder();
        if (!str1.contains(str2)) return "";

        int i = 0, j = 0;
        while (true) {
            if (i < str1.length() && j<str2.length()) {
                if(str1.charAt(i)==str2.charAt(j)){
                    if(res.isEmpty()){
                        res.append(str1.charAt(i));
                        i++;
                        j++;
                    }
                    else{
                        if(str1.charAt(i)!=res.charAt(0)){
                            res.append(str1.charAt(i));
                            i++;
                            j++;
                        }
                        else {
                            break;
                        }

                    }

                }
            }
            else{
                break;
            }
        }

        return res.toString();
    }

}
