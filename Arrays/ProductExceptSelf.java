import java.util.*;

public class ProductExceptSelf {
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
        int[] ans=product(arr);
        System.out.println("The product Except self array:"+Arrays.toString(ans));

        in.close();
    }

    public static int[] product(int[] arr)
    {
        int[] ans=new int[arr.length];
        int[] left=new int[arr.length];
        int[] right=new int[arr.length];
        left[0]=1;
        right[arr.length-1]=1;
        for(int i=1;i<arr.length;i++)
        {
            left[i]=left[i-1]*arr[i-1];
        }

        for(int j=arr.length-2;j>=0;j--)
        {
            right[j]=right[j+1]*arr[j+1];
        }

        for(int i=0;i<arr.length;i++)
        {
            ans[i]=left[i]*right[i];
        }

        return ans;
    }
}
