// Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.

// Notice that the solution set must not contain duplicate triplets.

import java.util.*;

public class ThreeSum{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the array size:");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the array elements:");
        for(int i=0;i<n;i++)
        {
            arr[i] = in.nextInt();
        }
        List<List<Integer>> ans = solution(arr);
        if(ans==null)
        {
            System.out.println("There is no solution...");
        }else{
            System.out.println("The solution is:"+ans);
        }
        in.close();
    }

    public static List<List<Integer>> solution(int[] nums)
    {
        if(nums==null || nums.length<3)
        {
            return new ArrayList<>();
        }
        Arrays.sort(nums);
        Set<List<Integer>> res = new HashSet<>();
        for(int i=0;i<nums.length-2;i++)
        {
            int left = i+1;
            int right = nums.length-1;
            while(left<right)
            {
                int sum = nums[i]+nums[left]+nums[right];
                if(sum==0)
                {
                    res.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    left++;
                    right--;
                }else if(sum<0)
                {
                    left++;
                }else{
                    right--;
                }
            }
        }
        return new ArrayList<>(res);
    }
}