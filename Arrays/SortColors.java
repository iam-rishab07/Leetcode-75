import java.util.Arrays;
import java.util.Scanner;

public class SortColors {
    
    public static void sortColors(int[] nums)
    {
        int low = 0, mid = 0, high = nums.length-1;
        while(mid<=high)
        {
            if(nums[mid]==0)
            {
                int temp = nums[mid];
                nums[mid++] = nums[low];
                nums[low++] = temp;
            }else if(nums[mid]==1)
            {
                mid++;
            }else{
                int temp = nums[mid];
                nums[mid++] = nums[high];
                nums[high--] = temp;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter the array elements (0,1,2) : ");
        for(int i=0;i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
        sortColors(arr);
        System.out.println("The sorted array:"+Arrays.toString(arr));

        sc.close();
    }
}
