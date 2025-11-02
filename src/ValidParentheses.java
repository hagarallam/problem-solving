import java.util.Stack;

public class ValidParentheses {
    public static void main(String[] args) {
        System.out.println(isValid( "(){}}{"));
    }

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        if(s.length()==1) return false;

        for(Character c : s.toCharArray()){
            if(c=='(' || c=='{' || c=='['){
                stack.push(c);
            }
            else if(c==')' || c=='}' || c==']') {
                if(stack.size()>0 && (c-stack.peek() == 2 || c-stack.peek() == 1) ) {
                    stack.pop();
                }
                else{
                    return false;
                }
            }
        }
        if(stack.size()>0) return false;
        return true;
    }
}
