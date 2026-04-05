import java.util.Scanner;
import java.util.Arrays;

class Solution2 {
    public boolean isAnagram(String s, String t) {
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();

        Arrays.sort(sArr);
        Arrays.sort(tArr);

        return Arrays.equals(sArr,tArr);
    }
}
public class ValidAnagram {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter 1st string :");
            String s = sc.nextLine();
            System.out.println("enter 2nd string :");
            String t = sc.nextLine();
            Solution2 so = new Solution2();
            Boolean res =so.isAnagram(s,t);
            if(res)
            {
                System.out.println("The string is a valid Anagram");
            }else{
                System.out.println("The string is not a valid Anagram :(");
            }

            sc.close();
    }
}
