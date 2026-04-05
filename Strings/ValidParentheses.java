import java.util.Scanner;
import java.util.Stack;

class Solution1 {
    public boolean isValid(String s) {
        //Stack to store Characters in string
        Stack <Character> stack = new Stack<>();
        // loop through characters in string
        for(char ch :s.toCharArray())
        {
            //Push opening brackets onto stack
            if(ch=='(' || ch=='[' || ch=='{')
            {
                stack.push(ch);
            }else{
                //if stack is empty or doesnt match, return false
                if (stack.isEmpty() || (ch == ')' && stack.pop() != '(') || (ch == '}' && stack.pop() != '{') || (ch == ']' && stack.pop() != '[')) {
                    return false;
                }
            }
        }
        //Return true if stack is empty
        return stack.isEmpty();
    }
}
public class ValidParentheses {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter a string containing only parentheses:");
            String s = sc.nextLine();
            Solution1 so = new Solution1();
            Boolean res =so.isValid(s);
            if(res)
            {
                System.out.println("String is valid Parentheses!");
            }else{
                System.out.println("String is not a valid Parentheses :(");
            }

            sc.close();
    }
}
