import java.util.Scanner;

public class FirstLassOcc {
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
        int[] ans = Occurence(arr,target);
        if(ans[0]==-1 && ans[1]==-1)
        {
            System.out.println("\nTarget not found in the array...");
        }else{
            System.out.println("\nTarget "+target+" found in the array at index:\nFirst Occurence:"+ans[0]+"\nLast Occurence:"+ans[1]);
        }
        in.close();
    }

    public static int[] Occurence(int[] nums,int target)
    {
        int[] ans={-1,-1};
        int start = search(nums,target,true);
        int end = search(nums,target,false);

        ans[0] = start;
        ans[1] = end;
        
        return ans; 
    }

    public static int search(int[] nums, int target, boolean first)
    {
        int ans = -1;
        int start = 0;
        int end = nums.length-1;
        while(start<=end)
        {
            int mid = start + (end-start)/2;
            if(target<nums[mid])
            {
                end = mid -1;
            }else if(target>nums[mid])
            {
                start = mid+1;
            }else{
                ans=mid;
                if(first)
                {
                    end=mid-1;
                }else{
                    start=mid+1;
                }
            }
        }
        return ans;
    }
}
