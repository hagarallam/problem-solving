import java.util.Stack;

public class RemoveStars {

    public static void main(String[] args) {
        System.out.println(removeStars("leet**cod*e"));
    }

    public static String removeStars(String s) {
        Stack<Character> stack = new Stack<>();
        StringBuilder res = new StringBuilder();
        for (char c : s.toCharArray()){
            if(c=='*'){
                stack.pop();
            }
            else{
                stack.push(c);
            }
        }

        while(!stack.isEmpty()){
            res.append(stack.pop());
        }
        return res.reverse().toString();
    }
}
