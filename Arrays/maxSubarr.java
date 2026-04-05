//Returns sum of maximum Subarray


import java.util.*;

public class maxSubarr {
    public static int maxSubArray(int[] nums) {
        int maxi=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            if(sum>maxi)
            {
                maxi=sum;
            }
            if(sum<0)
            {
                sum=0;
            }
        }
        return maxi;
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
        int ans=maxSubArray(arr);
        System.out.println("The Sum of max subarray is:"+ans);

        in.close();
    }
}
