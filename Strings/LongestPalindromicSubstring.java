// 5. Longest Palindromic Substring
//Given a string s, return the longest palindromic substring in s
import java.util.*;
class Solution4 {
    public String longestPalindrome(String s) {
       if(s==null || s.length()<=1)
       {
        return s;
       }
       String LPS = "";
       for(int i=1;i<s.length();i++)
       {
        //Consider for odd length
        int high = i;
        int low = i;
        while(s.charAt(low)==s.charAt(high))
        {
            low--;
            high++;
            if(low==-1 || high==s.length())
                break;
        }
        String palindrome = s.substring(low+1,high);
        if(palindrome.length()>LPS.length())
            LPS = palindrome;

        // Consider for even length
        high = i;
        low = i-1;
        while(s.charAt(low)==s.charAt(high))
        {
            low--;
            high++;
            if(low==-1 || high==s.length())
                break;
        }
        palindrome = s.substring(low+1,high);
        if(palindrome.length()>LPS.length())
            LPS=palindrome;
       }
       return LPS;
    }
}

public class LongestPalindromicSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = sc.nextLine();
        Solution4 so = new Solution4();
        String ans = so.longestPalindrome(input);
        System.out.println("The longest Palindromic Substring is : "+ans);

        sc.close();
    }
}
