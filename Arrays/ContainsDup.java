import java.util.HashSet;
import java.util.Scanner;

public class ContainsDup {
    
    public static boolean containsDuplicate(int[] nums) {
        HashSet <Integer> seen = new HashSet<>();
        for(int num:nums)
        {
            if(seen.contains(num))
            {
                return true;
            }
            seen.add(num);
        }
        return false;
    }
    public static void main(String[] args) {
         Scanner in = new Scanner(System.in);
        System.out.print("Enter Array size:");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter "+n+" Elements:");
        for(int i=0;i<n;i++)
        {
            arr[i] = in.nextInt();
        }

        boolean ans=containsDuplicate(arr);
        if(ans)
        {
            System.out.println("There exists a Duplicate Element in the array...");
        }else{
            System.out.println("All the elements in the array are unique...");
        }

        in.close();
    }
}
