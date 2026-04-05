// Given an array of integers nums which is sorted in ascending order, and an integer target, write a function to search target in nums. If target exists, then return its index. Otherwise, return -1.

// You must write an algorithm with O(log n) runtime complexity
//Binary search

import java.util.*;

public class BS{
    public static void main(String[] args) {
        System.out.print("Enter the size of array:");
        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the array elements in ascending order:");
        for(int i=0;i<n;i++)
        {
            arr[i] = in.nextInt();
        }
        System.out.print("Enter the target element:");
        int target = in.nextInt();
        int ans = search(arr,target);
        if(ans==-1)
        {
            System.out.println("Target not found in the array...");
        }else{
            System.out.println("Target "+target+" found in the array at index: "+ans);
        }
        in.close();
    }

    public static int search(int[] nums,int target)
        {
            int start = 0;
            int end = nums.length-1 ;
            while(start<=end){
                int mid = start +(end-start)/2;
                if(target==nums[mid])
                {
                    return mid;
                }else if(target<nums[mid])
                {
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
            return -1;
        }
}