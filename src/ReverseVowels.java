public class ReverseVowels {
    public static void main(String[] args) {
        System.out.println(reverseVowels("IceCreAm"));
    }

    public static String reverseVowels(String s) {
        char[] res =  s.toCharArray();
        int j = s.length()-1 ;
        for(int i = 0 ; i<j;){
            char c = s.charAt(i);
            char c2 = s.charAt(j);
            if(c=='a'||c=='A'|| c=='e' || c=='E'|| c=='i'||c=='I'|| c=='o'||c=='O' || c=='u'|| c=='U'){
                if(c2=='a'||c2=='A'||
                        c2=='e' || c2=='E'||
                        c2=='i'||c2=='I'||
                        c2=='o'||c2=='O' ||
                        c2=='u'|| c2=='U'){
                    res[i] = c2;
                    res[j] =c;
                    i++;
                    j--;
                }
                else{
                    j--;
                }
            }
            else{
                i++;
            }

        }
        return new String(res);
    }
}
