/*
You are given the customer visit log of a shop represented by a 0-indexed string customers consisting only of characters 'N' and 'Y':

if the ith character is 'Y', it means that customers come at the ith hour
whereas 'N' indicates that no customers come at the ith hour.
If the shop closes at the jth hour (0 <= j <= n), the penalty is calculated as follows:

For every hour when the shop is open and no customers come, the penalty increases by 1.
For every hour when the shop is closed and customers come, the penalty increases by 1.
Return the earliest hour at which the shop must be closed to incur a minimum penalty.

Note that if a shop closes at the jth hour, it means the shop is closed at the hour j

26/12/2025
 */

import java.util.*;
class Solution {
    public int bestClosingTime(String customers) {
        int minPenalty = 0;
        int bestTime = 0;
        int prefix = 0;
        for(int i=0;i<customers.length();i++)
        {
            char ch = customers.charAt(i);
            prefix += ch == 'Y'? -1:1;

            if(prefix<minPenalty)
            {
                bestTime = i+1;
                minPenalty = prefix;
            }
        }
        return bestTime;
    }
}
public class MinPenalty{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String for Customers (Y/N):");
        String customers = sc.nextLine();
        Solution so = new Solution();
        if(!(customers.charAt(0)=='N' || customers.charAt(0)=='Y'))
        {
            System.out.println("Enter a valid string!");
        }else{
            int ans = so.bestClosingTime(customers);
            System.out.println("The Best closing hour with min. penalty is : "+ans);
        }

        sc.close();
    }
}