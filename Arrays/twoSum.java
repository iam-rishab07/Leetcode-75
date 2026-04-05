import java.util.HashMap;
import java.util.Scanner;

public class twoSum {
    public static int[] twoSu(int arr[], int target)
    {
        HashMap <Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            int complement = target - arr[i];
            if(map.containsKey(complement))
            return new int[] {map.get(complement),i};
            map.put(arr[i],i);
        }
        return new int[] {};
    }
    

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter Array size:");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter "+n+" Elements:");
        for(int i=0;i<n;i++)
        {
            arr[i] = in.nextInt();
        }
        System.out.print("Enter target:");
        int target = in.nextInt();
        int[] result=twoSu(arr,target);
        if(result.length==2)
        {
            System.out.println("Answer at indices:["+result[0]+"],["+result[1]+"]");
        }else{
            System.out.println("No Two Sum Solution...");
        }

        in.close();
    }
}
