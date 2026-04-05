import java.util.*;

public class mergeSorted{

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1=m-1, p2=n-1, i=m+n-1;
        while(p2>=0)
        {
            if(p1>=0 && nums1[p1]>nums2[p2])
            {
                nums1[i--]=nums1[p1--];
            }else{
                nums1[i--]=nums2[p2--];
            }
        }
    }
    public static void main(String[] args) {
        mergeSorted solve = new mergeSorted();
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the array 1 size:");
        int m = in.nextInt();
        
        System.out.print("Enter the array 2 size:");
        int n = in.nextInt();
        int[] nums2 = new int[n];
        int[] nums1 = new int[(m+n)];
        System.out.print("e\nnter 1st sorted array:");
        for(int i=0;i<m;i++)
        {
            nums1[i] = in.nextInt();
        }
        System.out.print("enter 2nd sorted array:");
        for(int i=0;i<n;i++)
        {
            nums2[i] = in.nextInt();
        }

        solve.merge(nums1,m,nums2,n);

        System.out.print("\nThe merge sorted array is:"+Arrays.toString(nums1));

        in.close();
    }
}