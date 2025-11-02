public class CompressString {

    public static void main(String[] args) {
        char[] c = new char[]{'a','a','a','b','b','a','a'};
        System.out.println(compress(c));
    }

    public static int compress(char[] chars) {
        if(chars.length==1) return 1;
        int  count = 1 , write = 0   ;
        for (int i = 0; i < chars.length; i++) {
            if (i < chars.length - 1) {
                if (chars[i] == chars[i + 1]) {
                    count++;
                } else {
                    chars[write] = chars[i];
                    write++;
                    if (count > 1) {
                        for (char c : String.valueOf(count).toCharArray()) {
                            chars[write++] = c;
                        }
                        count=1;
                    }
                }
            }else {
                chars[write] = chars[i];
                write++;
                if (count > 1) {
                    for (char c : String.valueOf(count).toCharArray()) {
                        chars[write++] = c;
                    }
                    count = 1;
                }
            }
        }
        return write;
    }
}

