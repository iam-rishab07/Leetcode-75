//125.
//A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

//Given a string s, return true if it is a palindrome, or false otherwise.

import java.util.Scanner;

public class ValidPalindrome{
    public static boolean isPalindrome(String s)
    {
        if(s.isEmpty()){
            return true;
        }
        int start = 0;
        int last = s.length()-1;
        while(start<=last)
        {
            char currFirst = s.charAt(start);
            char currLast = s.charAt(last);
            if(!Character.isLetterOrDigit(currFirst)){
                start++;
            }else if(!Character.isLetterOrDigit(currLast))
            {
                last--;
            }else{
                if(Character.toLowerCase(currFirst)!=Character.toLowerCase(currLast))
                {
                    return false;
                }
                start++;
                last--;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String s = sc.nextLine();
        Boolean res = isPalindrome(s);
        if(res==true)
        {
            System.out.println("The above string is a valid palindrome !");
        }else{
            System.out.println("The above string is not a valid palindrome :(");
        }

        sc.close();
    }
}